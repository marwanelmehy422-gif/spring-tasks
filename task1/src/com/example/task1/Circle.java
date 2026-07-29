package com.example.task1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("CircleBean")
@Scope("singleton")
public class Circle implements Shape {

    private Draw2d draw2d;
    private Draw3d draw3d;
    private double radius;

    //    public Circle(double radius) {
//        this.radius = radius;
//    }
    @Autowired
    public Circle(Draw2d draw2d, Draw3d draw3d, @Value("${circle.radius}") double radius) {
        this.draw2d = draw2d;
        this.draw3d = draw3d;
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }

    @Override
    public void getArea() {
        System.out.printf("your area = %.2f%n", Math.PI * Math.pow(radius, 2));
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}
