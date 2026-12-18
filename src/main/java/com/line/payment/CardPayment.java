package com.line.payment;

public class CardPayment implements PaymentMethod{
    private String cardHolderName;
    private String cardNumber;
    private double availableLimit;
    public CardPayment(final String cardHolderName,final String cardNumber,final double availableLimit){
        if(cardHolderName == null || cardHolderName.isBlank()){
            throw new IllegalArgumentException("Invalid card holder name\nmust be not blank");
        }
        if(cardNumber == null || cardNumber.length() != 16){
            throw new IllegalArgumentException("Invalid Card number\nmust be 16 chars");
        }
        if(availableLimit < 1){
            throw  new IllegalArgumentException("Invalid available limit\nmust be greater than zero");
        }
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.availableLimit = availableLimit;
    }
    @Override
    public String getName(){
        return "Card ending " + cardNumber.substring(13);
    }
    @Override
    public double calculateFee(double orderTotal){
        return (orderTotal * 2) / 100.00;
    }
    @Override
    public boolean pay(double amount){
        return amount < availableLimit;
    }
}
