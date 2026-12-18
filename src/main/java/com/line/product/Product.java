package com.line.product;

import java.util.Objects;

public abstract class Product {
    private String id;
    private String name;
    private double basePrice;
    public Product(final String id,final String name,final double basePrice){
        if(id.isBlank()){
            throw new IllegalArgumentException("id is blank\nmust be not blank");
        }
        if(name.isBlank()){
            throw new IllegalArgumentException("name is blank\nmust be not blank");
        }
        if(basePrice < 0){
            throw new IllegalArgumentException("base price is negative\nmust be greater than zero");
        }
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getBasePrice(){
        return basePrice;
    }
    public abstract double calculateItemTotal(int quantity);
    protected boolean checkQuantity(int quantity){
        if(quantity < 1){
            throw new IllegalArgumentException("Invalid quantity must be greater than zero");
        }
        return true;
    };
    public abstract String getPricingNote();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Double.compare(basePrice, product.basePrice) == 0 && Objects.equals(id, product.id) && Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, basePrice);
    }
}
