package com.example.task1;

import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Component("dbBean")
public class DatabaseOperations {

    @PostConstruct
    public void connectToDatabase() {
        System.out.println("connection to database established .....");
    }

    @PreDestroy
    public void disconnectFromDatabase() {
        System.out.println("connection to database closed .....");
    }
}
