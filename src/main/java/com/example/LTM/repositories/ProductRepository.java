package com.example.LTM.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.LTM.entities.product;

@Repository
public interface ProductRepository extends JpaRepository<product, Long> {
    
}
