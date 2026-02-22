package com.OrderManagementSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Cart {

    public String cartId;
    public List<Item> items;
    public double totalPrice; 

    public Cart() {
        this.cartId = UUID.randomUUID().toString();
        items = new ArrayList<>();
        totalPrice = 0;
    }

    public void addItemToCart(Product p, int qty) {
        Item item = new Item(p, qty);
        items.add(item);
        totalPrice += (qty * p.price);
    }

    public void removeItemFromCart(Product p, int qty) {
        Optional<Item> item = items.stream().filter(i -> i.getProduct().name.equals(p.name))
                    .findFirst();
        
        if(item.isPresent()) {
            Item currItem = item.get();
            items.remove(currItem);
            totalPrice -= currItem.product.price * currItem.qty;
            
            int newQty = currItem.getQty() - qty;
            if(newQty != 0) {
                currItem.setQty(newQty);
                items.add(currItem);
                totalPrice += currItem.product.price * newQty;
            }
        }
    }

    public void emptyCart() {
        items = new ArrayList<>();
        totalPrice = 0;
    }


    
}
