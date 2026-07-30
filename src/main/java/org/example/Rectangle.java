package org.example;

public class Rectangle extends Shape implements Drawable {
    @Override
    public String getName() {
        return "Rectangle";
    }
    
    public void draw() {
        System.out.println("Rectangle was drawn");
    }
}