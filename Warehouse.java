package com.OrderManagementSystem;

public class Warehouse {

    Inventory inventory;
    Address address;

    public Warehouse(Inventory inventory, Address address) {
        this.inventory = inventory;
        this.address = address;
    }

    public void addProductToInventory(Product p, int qty) {
        inventory.addProduct(p, qty);
    }

    public void removeProductFromInventory(Product p, int qty) {
        inventory.removeProduct(p, qty);
    }


    
}
