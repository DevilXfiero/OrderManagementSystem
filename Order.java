package com.OrderManagementSystem;

import java.util.List;
import java.util.UUID;

public class Order {
    public String orderId;
    public User user;
    public Address billingAddress;
    public List<Item> items;
    public Payment payment;
    public Warehouse warehouse;
    public OrderStatus status;


    public Order(User user, Warehouse warehouse) {
        this.orderId = UUID.randomUUID().toString();
        this.user = user;
        this.items = user.cart.items;
        this.payment = new Payment();
        this.status = OrderStatus.UNDELIVERED;

    }
    


}
