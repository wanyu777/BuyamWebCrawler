package com.example.webcrawler.controllers;

import com.example.webcrawler.entities.Product;
import com.example.webcrawler.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product){
        if(productService.saveProduct(product)!= null){
            return productService.saveProduct(product);
        }
        return null;
    }

    @GetMapping
    public List<Product> getAllProducts(){
         return productService.getAllProducts();
    }

    @GetMapping("/{productId}")
    public Product getProduct(@PathVariable String productId){
         return productService.getProduct(productId);
    }
//    @GetMapping()
//    public String getAllProducts(Model model){
//        List<Product> productList = productService.getAllProducts();
//        model.addAttribute("products", productList);
//        return "index";
//    }

}
