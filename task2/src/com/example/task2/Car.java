package com.example.task2;

public class Car implements Vehicle {

    private DbOperations dbOperations;

    public Car(DbOperations dbOperations) {
        this.dbOperations = dbOperations;
    }

    @Override
    public void insert() {
        System.out.println(String.format("Inserting Car into DB url = %s username = %s", dbOperations.getUrl(), dbOperations.getUsername()));
    }
}
