package com.mycom.observer;

public class RegularCustomer implements Customer{
    public void update(double newRate){
        System.out.println("Regular customer notified: new rate " + newRate);
    }
}
