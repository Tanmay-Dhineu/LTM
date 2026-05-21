package com.example.LTM.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.LTM.entities.order;

@Repository
public interface OrderRepository extends JpaRepository<order, Long> {

    List<order> findByProductId(Long productId);

    List<order> findByStatus(String status);

    List<order> findByOrderDate(LocalDate orderDate);

    List<order> findByProductIdAndStatus(Long productId, String status);

    List<order> findByProductIdAndOrderDate(Long productId, LocalDate orderDate);

    List<order> findByStatusAndOrderDate(String status, LocalDate orderDate);

    List<order> findByProductIdAndStatusAndOrderDate(Long productId, String status, LocalDate orderDate);
}
