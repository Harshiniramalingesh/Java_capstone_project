package com.kovanlabs.capstoneproject.service;
import com.kovanlabs.capstoneproject.model.CartItem;
import com.kovanlabs.capstoneproject.model.Product;

import java.util.*;
public class CartService {
    private List<CartItem> cart = new ArrayList<>();

    public void addToCart(Product product, int qty){
        cart.add(new CartItem(product,qty));
    }

    public List<CartItem> getCart(){
        return cart;
    }

    public double getTotal(){
       double total = 0;

       for(CartItem item : cart){
           total += item.getTotal();
       }
       return total;
    }
}
