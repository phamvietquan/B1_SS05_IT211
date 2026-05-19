package com.example.b1_ss05_it211.bài3.repository;

import com.example.b1_ss05_it211.bài3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepositpry  extends JpaRepository<Product,Long> {

}
