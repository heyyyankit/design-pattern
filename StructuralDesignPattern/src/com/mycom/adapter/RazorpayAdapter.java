package com.mycom.adapter;

public class RazorpayAdapter implements BankPaymentProcessor{
    private RazorpayAPI razorpayAPI = new RazorpayAPI();

    public void processPayment(String account, double amount){
        razorpayAPI.makePayment(account, amount);
    }
}
