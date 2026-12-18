package com.line.product;

public class RegularProduct extends Product{
    public RegularProduct(final String id,final String name,final double basePrice){
        super(id,name,basePrice);
    }
    @Override
    public double calculateItemTotal(final int quantity){
        if(checkQuantity(quantity)){
            return this.getBasePrice() * quantity;
        };
        return -1;
    }
    @Override
    public String getPricingNote(){
        return "Standard price";
    }
}
