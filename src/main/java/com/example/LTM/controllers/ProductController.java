package com.example.LTM.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import com.example.LTM.entities.product;
import com.example.LTM.services.ProductService;

@RestController
@RequestMapping("/productsvv")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping
    public product createProduct(@Valid @RequestBody product product) {
        return productService.createProduct(product);
    }
}
