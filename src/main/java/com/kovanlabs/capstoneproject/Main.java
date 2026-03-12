package com.kovanlabs.capstoneproject;

import com.kovanlabs.capstoneproject.service.*;
import com.kovanlabs.capstoneproject.model.Product;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AuthService authService = new AuthService();

        System.out.println("Enter Username:");
        String username = sc.nextLine();

        System.out.println("Enter Password:");
        String password = sc.nextLine();

        boolean isLogin = authService.login(username, password);

        if (!isLogin) {
            System.out.println("Login Failed!");
            return;
        }

        System.out.println("Login Successful!");

        ProductService productService = new ProductService();
        CartService cartService = new CartService();

        System.out.println("\nAvailable Products:");

        for (Product p : productService.getProducts()) {
            System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice());
        }

        System.out.println("\nEnter Product ID:");
        int id = sc.nextInt();

        Product selectedProduct = productService.getProductById(id);

        if (selectedProduct == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.println("Enter Quantity:");
        int qty = sc.nextInt();

        cartService.addToCart(selectedProduct, qty);

        double total = cartService.getTotal();

        System.out.println("\nTotal Amount: " + total);

        Payment payment = new UPIPayment();
        payment.pay(total);

        OrderService orderService = new OrderService();
        orderService.saveOrder(username, total);

        System.out.println("\nOrder placed successfully and saved to database!");

        sc.close();



    }
}
