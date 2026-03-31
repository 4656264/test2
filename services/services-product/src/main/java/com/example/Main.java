package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


@EnableDiscoveryClient
@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        System.out.println("services-product started!");
        SpringApplication.run(Main.class, args);
    }
}