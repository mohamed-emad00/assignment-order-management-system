package com.line.payment;

public class WalletPayment  implements PaymentMethod{
    private String phoneNumber;
    private double balance;
    public WalletPayment(final String phoneNumber, final double balance){
        if (phoneNumber == null || phoneNumber.length() != 11 || !phoneNumber.startsWith("01")) {
            throw new IllegalArgumentException("Invalid phone number\nMust be starts with 01 and contains 11 digits");
        }
        if(balance < 0){
            throw new IllegalArgumentException("Invalid balance\nMust be greater than or equal 0");
        }
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }
    @Override
    public String getName(){
        return "Wallet " + phoneNumber;
    }
    @Override
    public double calculateFee(double orderTotal){
        return 0.00;
    }
    @Override
    public boolean pay(double amount){
        if(balance < amount){
            return false;
        }
        balance = balance - amount;
        return true;
    }

}
