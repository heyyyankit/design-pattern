package com.mycom.factory;

public class AccountFactory {
    public static Account getAccount(String type){
        if(type.equalsIgnoreCase("Savings")){
            return new SavingAccount();
        }
        else if(type.equalsIgnoreCase("current")){
            return new CurrentAccount();
        }
        throw new IllegalArgumentException("invalid");
    }
}
