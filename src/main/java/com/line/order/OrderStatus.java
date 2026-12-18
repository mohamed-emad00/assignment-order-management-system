package com.line.order;

public enum OrderStatus {
    PENDING("Waiting for payment"),
    PAID("Paid, waiting to be shipped"),
    SHIPPED("On the way to customer"),
    DELIVERED("Delivered to the customer"),
    CANCELLED("Cancelled");
    private final String label;
    OrderStatus(final String label){
        this.label = label;
    }
    public String getLabel(){
        return this.label;
    }
    public boolean canMoveTo(OrderStatus next){
        if(next == null || next == this){
            return false;
        }
        switch(this){
            case PENDING :
                if(next == PAID || next == CANCELLED){
                    return true;
                }else{
                    return false;
                }
            case PAID:
                if(next == SHIPPED || next == CANCELLED){
                    return true;
                }else{
                    return false;
                }
            case SHIPPED:
                if(next == DELIVERED){
                    return true;
                }else{
                    return false;
                }
            case DELIVERED:
            case CANCELLED:
            default:
                return false;
        }
    }
}
