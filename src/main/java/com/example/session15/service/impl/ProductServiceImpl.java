package com.example.session15.service.impl;

import com.example.session15.model.dto.request.ProductRequest;
import com.example.session15.model.dto.response.ProductResponse;
import com.example.session15.model.entity.Product;
import com.example.session15.repository.ProductRepository;
import com.example.session15.service.ProductService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Transactional
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ObjectMapper objectMapper;
    @Override
    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();

        return objectMapper.convertValue(products,new  TypeReference<List<ProductResponse>>(){});
    }

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {

       Product product=objectMapper.convertValue(productRequest, Product.class);
        Product savedProduct=productRepository.save(product);
        return objectMapper.convertValue(savedProduct,ProductResponse.class);
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {

        Product product=productRepository.findById(id).orElseThrow(()->new RuntimeException("product not found"));

        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        product.setDescription(productRequest.getDescription());
        product.setToppings(productRequest.getToppings());
        product.setSize(productRequest.getSize());
        Product savedProduct=productRepository.save(product);

        return objectMapper.convertValue(savedProduct,ProductResponse.class);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product=productRepository.findById(id).orElseThrow(()->new RuntimeException("product not found"));
        productRepository.delete(product);

    }
}
