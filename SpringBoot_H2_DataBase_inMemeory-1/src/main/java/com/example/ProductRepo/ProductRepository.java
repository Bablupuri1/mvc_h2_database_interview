package com.example.ProductRepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ProductServices.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
