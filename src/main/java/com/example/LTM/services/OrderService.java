package com.example.LTM.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.LTM.entities.order;
import com.example.LTM.entities.product;
import com.example.LTM.repositories.OrderRepository;

import com.example.LTM.exceptions.InsufficientStockException;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductService productService;

    public List<order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional
    public order createOrder(order order) {
        // 1. Fetch product
        product product = productService.getProductById(order.getProductId());

        // 2. Check stock availability
        if (product.getStock() < order.getQuantity()) {
            throw new InsufficientStockException("Insufficient stock for product id: " + order.getProductId() + 
                    ". Available stock: " + product.getStock());
        }

        // 3. Deduct stock
        product.setStock(product.getStock() - order.getQuantity());
        productService.saveProduct(product);

        // 4. Set order date if not set
        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDate.now());
        }

        // 5. Save and return order
        return orderRepository.save(order);
    }

    public List<order> getOrdersByProductId(Long productId) {
        return orderRepository.findByProductId(productId);
    }

    public List<order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    public List<order> getOrdersByOrderDate(LocalDate orderDate) {
        return orderRepository.findByOrderDate(orderDate);
    }

    public List<order> getOrdersByProductIdAndStatus(Long productId, String status) {
        return orderRepository.findByProductIdAndStatus(productId, status);
    }

    public List<order> getOrdersByProductIdAndOrderDate(Long productId, LocalDate orderDate) {
        return orderRepository.findByProductIdAndOrderDate(productId, orderDate);
    }

    public List<order> getOrdersByStatusAndOrderDate(String status, LocalDate orderDate) {
        return orderRepository.findByStatusAndOrderDate(status, orderDate);
    }

    public List<order> getOrdersByProductIdAndStatusAndOrderDate(Long productId, String status, LocalDate orderDate) {
        return orderRepository.findByProductIdAndStatusAndOrderDate(productId, status, orderDate);
    }
}
