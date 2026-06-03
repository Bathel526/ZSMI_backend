package com.zmsi.service;

import com.zmsi.data.UserPromptResponse;
import com.zmsi.dto.ProductTO;

import java.util.List;

public interface ChatGPTService {
    String processChatGPT(String query);

    void createEmbeddings();

    UserPromptResponse processUserPromptWithEmbeddings(String query);

    List<ProductTO> createUserPromptEmbeddingAndFindClosest(String prompt, int amountOfClosest);
}
