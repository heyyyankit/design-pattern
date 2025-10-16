package com.mycom.observer;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Customer> customerList = new ArrayList<>();
    private double interestRate;

    public void addCustomer(Customer customer){
        customerList.add(customer);
    }

    public void setInterestRate(double rate){
        this.interestRate = rate;
        notifyCustomers();
    }
    private void notifyCustomers(){
        for(Customer customer : customerList){
            customer.update(interestRate);
        }
    }
}
