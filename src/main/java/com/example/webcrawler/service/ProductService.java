package com.example.webcrawler.service;

import com.example.webcrawler.entities.Product;

import java.util.List;

public interface ProductService {
    Product saveProduct(Product product);
    List<Product> getAllProducts();
    Product getProduct(String productId);
}
