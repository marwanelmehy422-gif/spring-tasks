package com.example.task1;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext container = new ClassPathXmlApplicationContext("applicationContext.xml");

        Shape circle = (Shape) container.getBean("circleBean");
        Shape rectangle = (Shape) container.getBean("rectangleBean");

        circle.draw();
        rectangle.draw();

    }
}
