package com.ecommerce;

public class CardPayment extends Payment {
    @Override
    public String pay(double amount) {
        return "Paid " + amount + " using Card";
    }
}
