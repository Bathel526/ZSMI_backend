package com.zmsi.service.impl;

import com.google.gson.Gson;
import com.zmsi.constans.Constants;
import com.zmsi.data.UserPromptResponse;
import com.zmsi.data.completions.ChatGPTMessage;
import com.zmsi.data.completions.ChatGPTRequest;
import com.zmsi.data.completions.ChatGPTResponse;
import com.zmsi.data.embeddings.EmbeddingRequest;
import com.zmsi.data.embeddings.EmbeddingResponse;
import com.zmsi.dto.ProductTO;
import com.zmsi.mapper.ProductMapper;
import com.zmsi.service.ChatGPTService;
import com.zmsi.service.ProductService;
import com.zmsi.util.WordEmbeddingDistance;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class ChatGPTServiceImpl implements ChatGPTService {

    private final ProductService productService;

    public ChatGPTServiceImpl(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public String processChatGPT(String query) {
        return askChatGPTCompletions(query, null);
    }

    @Override
    public void createEmbeddings() {
        productService.updateAllProductsWithEmbeddings();
    }

    @Override
    public UserPromptResponse processUserPromptWithEmbeddings(String query) {
        List<ProductTO> closestProducts = createUserPromptEmbeddingAndFindClosest(query, 5);
        String response = askChatGPTCompletions(query, closestProducts);

        UserPromptResponse userPromptResponse = new UserPromptResponse();
        userPromptResponse.setProducts(closestProducts);
        userPromptResponse.setResponse(response);

        return userPromptResponse;
    }

    @Override
    public List<ProductTO> createUserPromptEmbeddingAndFindClosest(String prompt, int amountOfClosest) {
        EmbeddingRequest request = new EmbeddingRequest();
        request.setInput(prompt);

        HttpPost httpPost = new HttpPost(Constants.OPEN_AI_EMBEDDINGS_URL);
        httpPost.setHeader("Authorization", "Bearer " + Constants.OPEN_AI_KEY);

        Gson gson = new Gson();
        String body = gson.toJson(request);
        log.info("createUserPromptEmbedding body: {}", body);

        List<ProductTO> products = productService.getProducts();

        try {
            StringEntity entity = new StringEntity(body, ContentType.APPLICATION_JSON);
            httpPost.setEntity(entity);
        } catch (Exception e) {
            log.error(e.getMessage());
        }

        try (CloseableHttpClient httpClient = HttpClients.createDefault();
             CloseableHttpResponse response = httpClient.execute(httpPost)) {

            String responseBody = EntityUtils.toString(response.getEntity());
            log.info("createUserPromptEmbedding responseBody: {}", responseBody);

            EmbeddingResponse embeddingResponse = gson.fromJson(responseBody, EmbeddingResponse.class);
            double[] embedding = embeddingResponse.getData().get(0).getEmbedding();
            List<ProductTO> closestProducts = WordEmbeddingDistance.findClosestProducts(embedding, products, amountOfClosest);
            int index = 1;
            for (ProductTO product : closestProducts) {
                log.info("createUserPromptEmbedding closest product #{}: product: {}; {}; {}", index, product.getName(), product.getProducer(), product.getDescription());
                index++;
            }
            return closestProducts;
        } catch (Exception e) {
            log.error(e.getMessage());
            return Collections.emptyList();
        }
    }

    private ArrayList<ChatGPTMessage> createGPTMessages(String query, List<ProductTO> products) {
        Collection<ChatGPTMessage> messages = new ArrayList<>();

        // SYSTEM PROMPT
        ChatGPTMessage systemPrompt = new ChatGPTMessage();
        systemPrompt.setRole("developer");
        systemPrompt.setContent(String.join(" ", Constants.GPT_SYSTEM_PROMPT));
        messages.add(systemPrompt);

        //USER PROMPT
        ChatGPTMessage userPrompt = new ChatGPTMessage();
        userPrompt.setRole("user");
        userPrompt.setContent(query);
        messages.add(userPrompt);

        //ASSISTANT PROMPT
        if (products != null) {
            List<String> productStrings = products.stream().map(ProductMapper::mapToStringWithDescription).collect(Collectors.toList());
            ChatGPTMessage assistantPrompt = new ChatGPTMessage();
            assistantPrompt.setRole("assistant");
            assistantPrompt.setContent(String.join(", ", productStrings));
            messages.add(assistantPrompt);
        }

        return new ArrayList<>(messages);
    }

    private String askChatGPTCompletions(String query, List<ProductTO> closestProducts) {
        ChatGPTRequest request = new ChatGPTRequest();
        request.setMessages(createGPTMessages(query, closestProducts));

        HttpPost httpPost = new HttpPost(Constants.OPEN_AI_COMPLETIONS_URL);
        httpPost.setHeader("Authorization", "Bearer " + Constants.OPEN_AI_KEY);

        Gson gson = new Gson();
        String body = gson.toJson(request);
        log.info("askChatGPTCompletions body: {}", body);

        try {
            StringEntity entity = new StringEntity(body, ContentType.APPLICATION_JSON);
            httpPost.setEntity(entity);
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }

        try (CloseableHttpClient httpClient = HttpClients.createDefault();
             CloseableHttpResponse response = httpClient.execute(httpPost)) {

            String responseBody = EntityUtils.toString(response.getEntity());
            log.info("askChatGPTCompletions responseBody: {}", responseBody);

            ChatGPTResponse chatGPTResponse = gson.fromJson(responseBody, ChatGPTResponse.class);
            return chatGPTResponse.getChoices().get(0).getMessage().getContent();
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }
}
