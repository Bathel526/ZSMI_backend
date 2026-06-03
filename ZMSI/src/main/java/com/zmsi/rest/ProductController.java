package com.zmsi.rest;

import com.zmsi.dto.ProductTO;
import com.zmsi.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/v1/product")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<ProductTO>> getAllProducts() {
        List<ProductTO> response = productService.getProducts();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @GetMapping("/image/{filename}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Resource> getProductImage(@PathVariable String filename) {
        try {
            return ResponseEntity
                    .ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(productService.getProductImage(filename));
        } catch (Exception e) {
            log.error("getProductImage error: {}", e.getMessage());
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
}
