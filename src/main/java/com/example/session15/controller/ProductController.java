package com.example.session15.controller;

import com.example.session15.model.dto.request.ProductRequest;
import com.example.session15.model.dto.response.ProductResponse;
import com.example.session15.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    @GetMapping
    @PreAuthorize("hasAnyRole('CUSTOMER') or hasAnyRole('ADMIN') or hasAnyRole('STAFF')")
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN') or hasAnyRole('STAFF')")
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest productRequest) {
        return  ResponseEntity.ok(productService.createProduct(productRequest));
    }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN') or hasAnyRole('STAFF')")
    public ResponseEntity<ProductResponse> updateProduct(@RequestBody ProductRequest productRequest, @PathVariable Long id) {
        return ResponseEntity.ok(productService.updateProduct(id, productRequest));
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN') or hasAnyRole('STAFF')")
    public ResponseEntity<ProductResponse> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok().build();
    }
}
