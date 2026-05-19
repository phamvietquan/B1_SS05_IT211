package com.example.b1_ss05_it211.bài3.service;

import com.example.b1_ss05_it211.bài3.entity.Product;
import com.example.b1_ss05_it211.bài3.repository.ProductRepositpry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepositpry productRepositpry;
    public List<Product> getAllProduct(){
        return productRepositpry.findAll();
    }
    public Optional<Product> getProductById(Long id){
        return productRepositpry.findById(id);
    }
    public Product createProduct(Product product){
        return productRepositpry.save(product);
    }
}
