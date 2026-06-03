package com.zmsi.data.embeddings;

import lombok.Data;

@Data
public class EmbeddingObject {
    private String object;
    private int index;
    private double[] embedding;
}
