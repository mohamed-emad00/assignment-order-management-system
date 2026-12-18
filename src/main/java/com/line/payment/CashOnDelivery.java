package com.line.payment;

public class CashOnDelivery implements PaymentMethod{
    @Override
    public String getName(){
        return "Cash On Delivery";
    }
    @Override
    public double calculateFee(double orderTotal){
        return 25.00;
    }
    @Override
    public boolean pay(double amount){
        if(amount < 0 || amount > 5000){
            return false;
        }else {
            return true;
        }
    }
}
