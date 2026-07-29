package com.example.task1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("SquareBean")
@Scope("prototype")
public class Square implements Shape {

    private Draw2d draw2d;
    private Draw3d draw3d;
    private double side;

    @Autowired
    public void setDraw2d(Draw2d draw2d) {
        this.draw2d = draw2d;
    }

    @Autowired
    public void setDraw3d(Draw3d draw3d) {
        this.draw3d = draw3d;
    }

    @Autowired
    @Value("${square.side}")
    public void setSide(double side) {
        this.side = side;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Square");
    }

    @Override
    public void getArea() {
        System.out.printf("your area = %.2f%n", side * side);
    }
}
