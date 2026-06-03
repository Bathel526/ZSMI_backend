package com.zmsi.data.embeddings;

import lombok.Data;

@Data
public class EmbeddingRequest {
    private String model = "text-embedding-ada-002";
    private String input;
}
