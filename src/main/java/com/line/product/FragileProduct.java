package com.line.product;

public class FragileProduct extends Product{
    private double packagingFee;

    public FragileProduct(final String id,final String name,final double basePrice,final double packagingFee){
        super(id,name,basePrice);
        if(packagingFee < 0){
            throw new IllegalArgumentException("Invalid packaging fee\nMust be >= 0");
        }
        this.packagingFee = packagingFee;
    }
    @Override
    public double calculateItemTotal(final int quantity){
        if(checkQuantity(quantity)){
            return (this.getBasePrice() + this.packagingFee) * quantity;
        }
        return -1;
    }
    @Override
    public String getPricingNote(){
        return "+ " + this.packagingFee + " packaging fee per unit";
    }
}
