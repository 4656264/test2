package com.example.service.impl;

import com.example.feign.ProductFeignClient;
import com.example.order.Order;
import com.example.product.Product;
import com.example.service.OrderService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    DiscoveryClient discoveryClient;
    @Autowired
    RestTemplate restTemplate;
    @Autowired
    ProductFeignClient productFeignClient;
    @Override
    public Order createOrder(Long id, Long productId) {

//        Product product = getProductFromRemote(productId);
        //使用feign完成调用
        Product product = productFeignClient.getProductById(productId);

        Order order = new Order();

        order.setId(0L);
        order.setName("kaka");
        order.setDescription("lulu");
        order.setNum(1L);
        order.setPrice(product.getPrice().multiply(new BigDecimal(order.getNum())));
        order.setProducts(Arrays.asList( product));

        return order;
    }

    private Product getProductFromRemote(Long productId){
        List<ServiceInstance> instances = discoveryClient.getInstances("service-product");
        ServiceInstance serviceInstance = instances.get(0);
        String url = "http://" + serviceInstance.getHost() + ":" + serviceInstance.getPort() + "/product/" + productId;

        Product producct = restTemplate.getForObject(url, Product.class);
        return producct;
    }

    /**
     * 使用@LoadBalancerClient注解
     * @param productId
     * @return
     */
    private Product getProductFromRemoteWithLoadBalancerAnnotation(Long productId){
        String url = "http://service-product/product/" + productId;
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }


}



























