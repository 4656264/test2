package com.example.service.impl;


import com.example.product.Product;
import com.example.service.ProductService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ProductServiceImpl implements ProductService {

    @Override
    public Product getProductById(Long id) {
        Product product = new Product();
        product.setId(1L);
        product.setName("lala");
        product.setDescription("lala");
        product.setPrice(new BigDecimal(1.0));

        return product;
    }
}
