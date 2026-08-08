package com.example.task1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext container = new ClassPathXmlApplicationContext("applicationContext.xml");

        Shape circle = (Shape) container.getBean("circle");
        Shape circle1 = (Shape) container.getBean("circle");
        Shape square = (Shape) container.getBean("square");
        Shape square2 = (Shape) container.getBean("square");

        circle.draw();
        square.draw();

        System.out.println(circle);
        System.out.println(circle1);
        System.out.println(square);
        System.out.println(square2);

        DatabaseOperations db = (DatabaseOperations) container.getBean("databaseOperations");

        ((ClassPathXmlApplicationContext) container).close();

        circle.getArea();
        square.getArea();

        System.out.println("-------------------------------------------------------------------");

        AnnotationConfigApplicationContext container2 = new AnnotationConfigApplicationContext(AppConfig.class);

        Shape circle3 = (Shape) container2.getBean("circle");
        Shape circle4 = (Shape) container2.getBean("circle");
        Shape square3 = (Shape) container2.getBean("square");
        Shape square4 = (Shape) container2.getBean("square");

        circle3.draw();
        square3.draw();

        System.out.println(circle3);
        System.out.println(circle4);
        System.out.println(square3);
        System.out.println(square4);

        DatabaseOperations db1 = (DatabaseOperations) container2.getBean("databaseOperations");

        container2.close();

        circle3.getArea();
        square3.getArea();

    }
}