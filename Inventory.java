package com.OrderManagementSystem;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    public Map<Product, Integer> productsAvailable;
    public double total;

    public Inventory() {
        this.productsAvailable = new HashMap<>();
        this.total = 0;
    }

    public void addProduct(Product product, int qty) {
        
        if(productsAvailable.containsKey(product)) {
            Integer currStock = productsAvailable.get(product);
            currStock += qty;
            productsAvailable.put(product, currStock);
        
        } else {
            productsAvailable.put(product, qty);
        }
    }

    public void removeProduct(Product product, int qty) {
        
        if(productsAvailable.containsKey(product)) {
            Integer currStock = productsAvailable.get(product);
            currStock -= qty;
            productsAvailable.put(product, currStock);
        }
        
    }


}
