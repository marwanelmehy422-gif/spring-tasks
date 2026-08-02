package com.example.task2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext container = new ClassPathXmlApplicationContext("applicationContext.xml");

        Vehicle car = (Vehicle) container.getBean("CarBean");
        Vehicle plane = (Vehicle) container.getBean("PlaneBean");

        car.insert();
        plane.insert();
    }
}