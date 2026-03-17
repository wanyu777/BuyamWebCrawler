package com.example.webcrawler.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.webcrawler.entities.Product;

public interface ProductRepository extends JpaRepository<Product, String> {
    @Override
    boolean existsById(String productId);
}
