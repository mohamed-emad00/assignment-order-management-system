package com.line.product;

public class BulkProduct extends Product{

    private int bulkThreshold;
    private int discountPercent;

    public BulkProduct(final String id,final String name,final double basePrice , final int bulkThreshold,final int discountPercent){
        super(id,name,basePrice);
        if(bulkThreshold < 2){
            throw new IllegalArgumentException("Invalid bulk threshold\nMust be at least 2");
        }
        this.bulkThreshold = bulkThreshold;

        if(discountPercent < 1 || discountPercent > 50){
            throw new IllegalArgumentException("Invalid discount percent\nMust be between >= 1 to <= 50");
        }
        this.discountPercent = discountPercent;
    }
    @Override
    public double calculateItemTotal(final int quantity){
        if(checkQuantity(quantity)) {
            double total = getBasePrice() * quantity;
            if (quantity >= bulkThreshold) {
                total -= (getBasePrice() * discountPercent);
            }
            return total;
        }
        return -1;
    }
    @Override
    public String getPricingNote(){
        return discountPercent + "% off when buying " + bulkThreshold + " Or more";
    }

}
