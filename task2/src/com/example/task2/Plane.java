package com.example.task2;

public class Plane implements Vehicle {

    private DbOperations dbOperations;

    public void setDbOperations(DbOperations dbOperations) {
        this.dbOperations = dbOperations;
    }

    @Override
    public void insert() {
        System.out.println(String.format("Inserting Plane into DB url = %s username = %s", dbOperations.getUrl(), dbOperations.getUsername()));
    }
}
