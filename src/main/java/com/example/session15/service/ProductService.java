package com.example.session15.service;

import com.example.session15.model.dto.request.ProductRequest;
import com.example.session15.model.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    List<ProductResponse> getAllProducts();
    ProductResponse createProduct(ProductRequest productRequest);
    ProductResponse updateProduct(Long id,ProductRequest productRequest);
    void deleteProduct(Long id);
}
