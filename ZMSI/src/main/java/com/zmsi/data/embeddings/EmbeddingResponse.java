package com.zmsi.data.embeddings;

import lombok.Data;

import java.util.List;

@Data
public class EmbeddingResponse {
    private List<EmbeddingObject> data;
}
