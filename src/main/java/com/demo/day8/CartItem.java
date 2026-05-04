package com.demo.day8;

import java.time.LocalDateTime;

public class CartItem {
    private Product product;
    private int quantity;
    private LocalDateTime addedTimestamp;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.addedTimestamp = LocalDateTime.now();
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public LocalDateTime getAddedTimestamp() { return addedTimestamp; }

    public void setQuantity(int quantity) {
        if(quantity <= 0)
            throw new IllegalArgumentException("Quantity must be greater than zero");
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }
}
