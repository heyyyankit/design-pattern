package com.mycom.factory;

public class MainBankAccount {
    public static void main(String[] args){
        Account acc1 = AccountFactory.getAccount("savings");
        acc1.accountType();
        Account acc2 = AccountFactory.getAccount("current");
        acc2.accountType();
    }
}
/*
* dont foucs on Account interface here, its useless
*
* whenever we want account with some type, we will give it to factory and
* factory will make class with complexity and return ( we dont need to pass parameter and all)
*
* its like a kind of abstraction only (like in segment tree)
*
*
* */
