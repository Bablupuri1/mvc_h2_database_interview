package com.example.ProductServices;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ProductRepo.ProductRepository;

import jakarta.annotation.PostConstruct;

@Service
public class ProductServices {

    @Autowired
    private ProductRepository repo;

    
    @PostConstruct
    public void initDummyData() {
    System.out.println("After Initilizations Execute PostConstruct");
        repo.save(new Product(101, "Shirt", 1000.10));
        repo.save(new Product(102, "Jeans", 800.10));
    }

    public List<Product> getProducts() {
        return repo.findAll(); // अब DB से आएगा
    }
}
