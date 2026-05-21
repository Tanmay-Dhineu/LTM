package com.example.LTM.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.LTM.entities.order;
import com.example.LTM.services.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public List<order> getAllOrders(
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) java.time.LocalDate orderDate) {

        if (productId != null && status != null && orderDate != null) {
            return orderService.getOrdersByProductIdAndStatusAndOrderDate(productId, status, orderDate);
        } else if (productId != null && status != null) {
            return orderService.getOrdersByProductIdAndStatus(productId, status);
        } else if (productId != null && orderDate != null) {
            return orderService.getOrdersByProductIdAndOrderDate(productId, orderDate);
        } else if (status != null && orderDate != null) {
            return orderService.getOrdersByStatusAndOrderDate(status, orderDate);
        } else if (productId != null) {
            return orderService.getOrdersByProductId(productId);
        } else if (status != null) {
            return orderService.getOrdersByStatus(status);
        } else if (orderDate != null) {
            return orderService.getOrdersByOrderDate(orderDate);
        } else {
            return orderService.getAllOrders();
        }
    }

    @PostMapping
    public order createOrder(@Valid @RequestBody order order) {
        return orderService.createOrder(order);
    }
}
