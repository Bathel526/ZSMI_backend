package com.zmsi.mapper;

import com.zmsi.dto.ProductTO;
import com.zmsi.persistence.entity.ProductEntity;
import lombok.extern.slf4j.Slf4j;

import java.util.stream.Collectors;

@Slf4j
public final class ProductMapper {

    public static ProductTO mapToTO(final ProductEntity productEntity) {
        if (productEntity == null) {
            return null;
        }
        final ProductTO productTO = new ProductTO();
        productTO.setName(productEntity.getName());
        productTO.setProducer(productEntity.getProducent());
        productTO.setDescription(productEntity.getDescription());
        productTO.setPrice(productEntity.getPrice());
        productTO.setWeight(productEntity.getWeight());
        productTO.setImageName(productEntity.getImageName());
        productTO.setEmbedding(productEntity.getEmbedding());
        productTO.setCategoryNames(
                productEntity.getCategories()
                        .stream()
                        .map(CategoryMapper::mapToCategoryName)
                        .collect(Collectors.toList())
        );
        return productTO;

    }

    public static String mapToStringEmbedding(final ProductEntity productEntity) {
        if (productEntity == null ||
                productEntity.getName() == null || productEntity.getName().isEmpty() ||
                productEntity.getProducent() == null || productEntity.getProducent().name().isEmpty() ||
                productEntity.getDescription() == null || productEntity.getDescription().isEmpty() ||
                productEntity.getCategories() == null || productEntity.getCategories().isEmpty()
        ) {
            log.error("productEntity contains null or empty fields.");
            return "";
        }

        String categories = productEntity.getCategories().stream().map( CategoryMapper::mapToCategoryName ).collect(Collectors.joining(","));

        return productEntity.getName() + "; " +
                productEntity.getProducent() + "; " +
                categories + "; " +
                productEntity.getDescription();
    }

    public static String mapToStringWithDescription(final ProductTO productTO) {
        if (productTO == null ||
                productTO.getName() == null || productTO.getName().isEmpty() ||
                productTO.getProducer() == null || productTO.getProducer().name().isEmpty() ||
                productTO.getDescription() == null || productTO.getDescription().isEmpty() ||
                productTO.getCategoryNames() == null || productTO.getCategoryNames().isEmpty() ||
                productTO.getPrice() == null
        ) {
            log.error("productTO contains null or empty fields.");
            return "";
        }

        String categories = String.join(", ", productTO.getCategoryNames());

        return "Product: [Name: " + productTO.getName() + "; " +
                "Producer: " + productTO.getProducer() + "; " +
                "Categories: " + categories + "; " +
                "Description: " + productTO.getDescription() +
                "Price: " + productTO.getPrice() +
                "Weight: " + (productTO.getWeight() != null ? productTO.getWeight() : "No weight") + "]";
    }

}
