package com.OrderManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class User {

    public int userId;
    public String name;
    public int address;
    public Cart cart;
    public List<Integer> orderIds;

    public User(String name, int address) {
        this.name = name;
        this.address = address;
        this.cart = new Cart();
        this.orderIds = new ArrayList<>();
    }

    





}
