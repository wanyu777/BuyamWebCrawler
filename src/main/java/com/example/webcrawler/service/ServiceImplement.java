package com.example.webcrawler.service;

import com.example.webcrawler.entities.Product;
import com.example.webcrawler.repositories.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ServiceImplement implements ProductService {
    private final ProductRepository productRepository;

    public ServiceImplement(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product saveProduct(Product product) {

        if(product.getCrawledAt() == null){
            product.setCrawledAt(LocalDateTime.now());
        }

        if(!productRepository.existsById(product.getProductID())){
            return productRepository.save(product);
        }

        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {

        return productRepository.findAll(Sort.by(Sort.Direction.DESC, "crawledAt"));
    }

    @Override
    public Product getProduct(String productId) {
        return productRepository.findById(productId).orElse(null);
    }

}
