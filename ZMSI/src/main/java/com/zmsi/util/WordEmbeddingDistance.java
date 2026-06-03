package com.zmsi.util;

import com.zmsi.dto.ProductTO;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class WordEmbeddingDistance {

    public static double calculateCosineSimilarity(double[] vectorA, double[] vectorB) {
        if (vectorA.length != vectorB.length) {
            throw new IllegalArgumentException("Vectors must have the same length");
        }

        double dotProduct = 0.0;
        double magnitudeA = 0.0;
        double magnitudeB = 0.0;

        for (int i = 0; i < vectorA.length; i++) {
            dotProduct += vectorA[i] * vectorB[i];
            magnitudeA += Math.pow(vectorA[i], 2);
            magnitudeB += Math.pow(vectorB[i], 2);
        }

        magnitudeA = Math.sqrt(magnitudeA);
        magnitudeB = Math.sqrt(magnitudeB);

        if (magnitudeA == 0.0 || magnitudeB == 0.0) {
            return 1.0;
        }

        return dotProduct / (magnitudeA * magnitudeB);
    }

    public static double calculateCosineDistance(double[] vectorA, double[] vectorB) {
        return 1.0 - calculateCosineSimilarity(vectorA, vectorB);
    }

    public static List<ProductTO> findClosestProducts(double[] queryEmbedding, List<ProductTO> products, int k) {
        List<Map.Entry<ProductTO, Double>> distances = new ArrayList<>();

        for (ProductTO product : products) {
            String embedding = product.getEmbedding();
            if (embedding.isEmpty()) continue;
            double distance = calculateCosineDistance(queryEmbedding, EmbeddingConverter.convertStringToDoubleArray(embedding));
            distances.add(new AbstractMap.SimpleEntry<>(product, distance));
        }

        distances.sort(Map.Entry.comparingByValue());

        List<ProductTO> closestProducts = new ArrayList<>();
        for (int i = 0; i < Math.min(k, distances.size()); i++) {
            closestProducts.add(distances.get(i).getKey());
        }

        return closestProducts;
    }
}
