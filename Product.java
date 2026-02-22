package com.OrderManagementSystem;

import java.util.UUID;

public class Product {
    public String id;
    public String name;
    public double price;

    public Product(String name, double price) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.price = price;
    }


}
