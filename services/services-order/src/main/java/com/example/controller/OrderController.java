package com.example.controller;


import com.example.feign.ProductFeignClient;
import com.example.order.Order;
import com.example.properties.OrderPreoperties;
import com.example.service.OrderService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderPreoperties orderPreoperties;

    @GetMapping("/order/config")
    public String config(){
        String orderTimeOut = orderPreoperties.getTimeout();
        String orderAutoConfirm = orderPreoperties.getAutoConfirm();
        return "order.timeout:" + orderTimeOut + "order.auto-confirm:" + orderAutoConfirm;
    }
    @GetMapping("/order/create")
    public Order createOrder(@RequestParam("userId") Long id,
                             @RequestParam("productId") Long productId) {


        Order order = orderService.createOrder(id, productId);
        return order;
    }
}
