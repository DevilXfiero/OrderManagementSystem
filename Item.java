package com.OrderManagementSystem;

public class Item {

    public Product product;
    public Integer qty;


    public Item(Product product, Integer qty) {
        this.product = product;
        this.qty = qty;
    }


    public Product getProduct() {
        return product;
    }


    public void setProduct(Product product) {
        this.product = product;
    }


    public Integer getQty() {
        return qty;
    }


    public void setQty(Integer qty) {
        this.qty = qty;
    }




}
