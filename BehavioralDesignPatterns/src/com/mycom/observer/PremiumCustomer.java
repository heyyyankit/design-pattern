package com.mycom.observer;

public class PremiumCustomer implements Customer{
    public void update(double newRate){
        System.out.println("Premium Customer notified: new rate " + newRate);
    }
}
