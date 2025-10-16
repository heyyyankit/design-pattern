package com.mycom.singleton;

public class MainDbConnection {
    public static void main(String[] args) {
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        DatabaseConnection db3 = DatabaseConnection.getInstance();
        System.out.println(DatabaseConnection.objectCount);
    }
}
