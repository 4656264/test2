package com.example.service;


import com.example.order.Order;

public interface OrderService {

    Order createOrder(Long id, Long productId);
}
