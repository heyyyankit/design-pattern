package com.mycom.adapter;

public class MainAdapter {
    public static void main(String[] args) {
        BankPaymentProcessor payment = new RazorpayAdapter();
        payment.processPayment("sdfasd", 132);
    }
}
/*
* have our paymentMethod
* changed it, now new api have some other method
* so simply create a new adapter class and from there call the method of new class
* even when new api comes, we need to change only in adapter
*
* adapter is like mediator between our method (interface) and 3rd party api
*
*
*
* */