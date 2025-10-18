package com.rakmo.shantisagartrader;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private static Cart instance;
    private List<Product> cartItems;

    private Cart() {
        cartItems = new ArrayList<>();
    }

    public static synchronized Cart getInstance() {
        if (instance == null) {
            instance = new Cart();
        }
        return instance;
    }

    public void addToCart(Product product) {
        if (cartItems == null) { // ✅ Prevents crashes
            cartItems = new ArrayList<>();
        }
        cartItems.add(product);
    }

    public void removeFromCart(Product product) {
        if (cartItems != null) {
            cartItems.remove(product);
        }
    }

    public List<Product> getCartItems() {
        if (cartItems == null) { // ✅ Prevents NullPointerException
            cartItems = new ArrayList<>();
        }
        return new ArrayList<>(cartItems);
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product product : cartItems) {
            total += product.getPrice();
        }
        return total;
    }

    public void clearCart() {
        if (cartItems != null) {
            cartItems.clear();
        }
    }
}
