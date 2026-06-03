package com.zmsi.service.impl;

import com.google.gson.Gson;
import com.zmsi.constans.Constants;
import com.zmsi.data.embeddings.EmbeddingObject;
import com.zmsi.data.embeddings.EmbeddingRequest;
import com.zmsi.data.embeddings.EmbeddingResponse;
import com.zmsi.dto.ProductTO;
import com.zmsi.mapper.ProductMapper;
import com.zmsi.persistence.dao.ProductDao;
import com.zmsi.persistence.entity.ProductEntity;
import com.zmsi.service.ProductService;
import com.zmsi.util.EmbeddingConverter;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;

    public ProductServiceImpl(ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public List<ProductTO> getProducts() {
        return productDao.findAll()
                .stream()
                .map(ProductMapper::mapToTO)
                .collect(Collectors.toList());
    }

    @Override
    public Resource getProductImage(String filename) throws MalformedURLException {
        Path filePath = Paths.get(Constants.UPLOAD_DIR).resolve(filename);
        Resource resource = new UrlResource(filePath.toUri());

        if (resource.exists()) {
            log.info("Found image file: {}", filePath);
            return resource;
        } else {
            throw new MalformedURLException("Resource with name " + filename + " not found.");
        }
    }

    @Override
    public void updateProductWithEmbedding(EmbeddingObject embeddingObject, ProductEntity product) {
        try {
            double[] embedding = embeddingObject.getEmbedding();
            String stringEmbedding = EmbeddingConverter.convertDoubleArrayToString(embedding);
            product.setEmbedding(stringEmbedding);
            productDao.update(product);
            log.info("updateProductWithEmbedding updated product id:{} with embedding.", product.getId());
        } catch (Exception e) {
            log.error("updateProductWithEmbedding error: {}", e.getMessage());
        }
    }

    @Override
    public void updateAllProductsWithEmbeddings() {
        List<ProductEntity> products = productDao.findAll();

        for (ProductEntity product : products) {
            EmbeddingRequest request = new EmbeddingRequest();
            request.setInput(ProductMapper.mapToStringEmbedding(product));

            HttpPost httpPost = new HttpPost(Constants.OPEN_AI_EMBEDDINGS_URL);
            httpPost.setHeader("Authorization", "Bearer " + Constants.OPEN_AI_KEY);

            Gson gson = new Gson();
            String body = gson.toJson(request);
            log.info("createEmbeddings body: {}", body);

            try {
                StringEntity entity = new StringEntity(body, ContentType.APPLICATION_JSON);
                httpPost.setEntity(entity);
            } catch (Exception e) {
                log.error(e.getMessage());
            }

            try (CloseableHttpClient httpClient = HttpClients.createDefault();
                 CloseableHttpResponse response = httpClient.execute(httpPost)) {

                String responseBody = EntityUtils.toString(response.getEntity());
                log.info("createEmbeddings responseBody: {}", responseBody);

                EmbeddingResponse embeddingResponse = gson.fromJson(responseBody, EmbeddingResponse.class);
                updateProductWithEmbedding(embeddingResponse.getData().get(0), product);
            } catch (Exception e) {
                log.error(e.getMessage());
            }
        }
    }
}
