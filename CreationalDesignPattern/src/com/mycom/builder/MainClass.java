package com.mycom.builder;

public class MainClass {
    public static void main(String[] args) {
        LoanApplication application = new LoanApplication.Builder("Ankit").setType("Current").build();
        System.out.println(application.getApplicantName() +", type: "+ application.getType());
    }
}

/*
* creating obj of static inner class is by using dot(.) operator on outer class for access
*   new OuterClass.InnerClass(inner class constructor parameter).extraFunc().build();
*  constructor will return inner class obj and use extraFunc() for optional properties
*  and finally .build() on it will finally give
*  outer class obj which we are storing
*
*   Outer class will need Builder class as input, so directly we dont create it, pass
*   inner clas object from inside
*
*
* */