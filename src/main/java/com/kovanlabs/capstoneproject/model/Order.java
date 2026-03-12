package com.kovanlabs.capstoneproject.model;

import java.util.List;
public class Order {
    private String username;
    private List<CartItem> items;
    private double total;

    public Order(String username,List<CartItem> items,double total){
        this.username = username;
        this.items = items;
        this.total = total;
    }
}

