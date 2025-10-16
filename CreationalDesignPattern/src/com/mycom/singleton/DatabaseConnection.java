package com.mycom.singleton;

public class DatabaseConnection {
    private static DatabaseConnection object;
    public static int objectCount=0;
    private DatabaseConnection(){
        System.out.println("Connected to database");
    }
    public static synchronized DatabaseConnection getInstance(){
        if(object==null){
            objectCount++;
            object = new DatabaseConnection();
        }
        return object;
    }
}
/*
* singleton pattern
* need single object
* dont allow creating from outside => make consturctor private and store object inside class
* before constructing new obj, check if its already constructed or not
* if its, then return that object else create
*
* while making, "synchronized", cuz two thread might enter same time and check null condition same time
*
* */