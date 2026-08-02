package com.example.task1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext container = new ClassPathXmlApplicationContext("applicationContext.xml");

        Shape circle = (Shape) container.getBean("CircleBean");
        Shape square = (Shape) container.getBean("SquareBean");

        circle.draw2d();
        square.draw2d();
    }
}