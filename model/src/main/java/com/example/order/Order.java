package com.example.order;

import com.example.product.Product;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class Order {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Long num;
    private List<Product> products;
}
