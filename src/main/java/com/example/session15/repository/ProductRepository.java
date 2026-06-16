package com.example.session15.repository;

import com.example.session15.model.dto.request.ProductRequest;
import com.example.session15.model.dto.response.ProductResponse;
import com.example.session15.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByName(String name);
}
