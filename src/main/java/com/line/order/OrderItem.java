package com.line.order;

import com.line.product.Product;

import java.util.Objects;

public class OrderItem {
    private Product product;
    private int quantity;
    public OrderItem(final Product product,final int quantity){
        if(product == null){
            throw new IllegalArgumentException("Invalid product must be not null");
        }
        this.product = product;
        if(quantity < 1 || quantity > 50){
            throw new IllegalArgumentException("Invalid quantity must be between 1 to 50");
        }
        this.quantity = quantity;
    }
    public Product getProduct(){
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
    public double getTotal(){
        return product.calculateItemTotal(quantity);
    }
    public void increaseQuantity(int extra){
        if(extra < 1){
            throw new IllegalArgumentException("Invalid extra value must be greater than zero");
        }
        int newQuantity = extra + this.quantity;
        if(newQuantity < 1 || newQuantity > 50){
            throw new IllegalArgumentException("Invalid extra value quantity must be between 1 to 50");
        }
        this.quantity = newQuantity;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderItem orderItem = (OrderItem) o;
        return quantity == orderItem.quantity && Objects.equals(product, orderItem.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product, quantity);
    }
}
