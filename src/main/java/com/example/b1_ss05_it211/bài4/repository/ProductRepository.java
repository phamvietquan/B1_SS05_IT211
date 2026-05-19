package com.example.b1_ss05_it211.bài4.repository;


import com.example.b1_ss05_it211.bài4.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
