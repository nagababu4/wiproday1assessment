package com.demo.day8;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ShoppingCart {

    private static final int MAX_ITEMS = 50;

    // LinkedHashMap preserves insertion order
    private Map<String, CartItem> cartItems = new LinkedHashMap<>();

    public synchronized void addToCart(Product product, int quantity) {

        if(quantity <= 0)
            throw new IllegalArgumentException("Quantity must be positive");

        if(cartItems.size() >= MAX_ITEMS && !cartItems.containsKey(product.getProductId()))
            throw new IllegalStateException("Cart limit reached");

        if(!StockService.isStockAvailable(product.getProductId(), quantity))
            throw new IllegalStateException("Insufficient stock");

        if(cartItems.containsKey(product.getProductId())) {
            CartItem item = cartItems.get(product.getProductId());
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            cartItems.put(product.getProductId(), new CartItem(product, quantity));
        }
    }

    public synchronized void removeFromCart(String productId, int quantity) {

        CartItem item = cartItems.get(productId);
        if(item == null)
            throw new NoSuchElementException("Item not found in cart");

        if(quantity >= item.getQuantity()) {
            cartItems.remove(productId);
        } else {
            item.setQuantity(item.getQuantity() - quantity);
        }
    }

    public synchronized void updateQuantity(String productId, int quantity) {
        CartItem item = cartItems.get(productId);
        if(item == null)
            throw new NoSuchElementException("Item not found");
        item.setQuantity(quantity);
    }

    public double calculateTotal() {
        return cartItems.values()
                .stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    public double calculateTotalWithDiscount(Discount discount) {
        return discount.apply(calculateTotal());
    }

    public void displayCart() {
        cartItems.values().forEach(item -> {
            System.out.println(item.getProduct().getName() +
                    " | Qty: " + item.getQuantity() +
                    " | Price: ₹" + item.getProduct().getPrice());
        });
    }

    public Collection<CartItem> getItems() {
        return cartItems.values();
    }
}
