package com.example.ProductController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ProductServices.Product;
import com.example.ProductServices.ProductServices;

@RestController
public class ProductControllers {

    @Autowired
    private ProductServices productServices;

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productServices.getProducts();  // H2 से डेटा लाएगा
    }
}
