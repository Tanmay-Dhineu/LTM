package com.example.LTM.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.LTM.entities.product;
import com.example.LTM.repositories.ProductRepository;

import com.example.LTM.exceptions.ProductNotFoundException;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<product> getAllProducts() {
        return productRepository.findAll();
    }

    public product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
    }

    public product createProduct(product product) {
        return productRepository.save(product);
    }

    public product saveProduct(product product) {
        return productRepository.save(product);
    }
}
