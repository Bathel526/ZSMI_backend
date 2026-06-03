package com.zmsi.service;

import com.zmsi.data.embeddings.EmbeddingObject;
import com.zmsi.dto.ProductTO;
import com.zmsi.persistence.entity.ProductEntity;
import org.springframework.core.io.Resource;

import java.net.MalformedURLException;
import java.util.List;

public interface ProductService {
    List<ProductTO> getProducts();
    Resource getProductImage(String filename) throws MalformedURLException;
    void updateProductWithEmbedding(EmbeddingObject embeddingObject, ProductEntity product);
    void updateAllProductsWithEmbeddings();
}
