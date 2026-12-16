package com.ecommerce;

public class UpiPayment extends Payment{
	    @Override
	    public String pay(double amount) {
	        return "Paid " + amount + " using UPI";
	    }

}
