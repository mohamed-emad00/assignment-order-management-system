package com.line.payment;

public interface PaymentMethod {
    String getName();
    double calculateFee(double orderTotal);
    boolean pay(double amount);
}
