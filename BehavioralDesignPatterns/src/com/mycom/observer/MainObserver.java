package com.mycom.observer;

public class MainObserver {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.addCustomer(new RegularCustomer());
        bank.setInterestRate(5);
        bank.addCustomer(new PremiumCustomer());
        bank.addCustomer(new PremiumCustomer());

        bank.setInterestRate(10);
//        bank.notifyCustomer();
    }
}

