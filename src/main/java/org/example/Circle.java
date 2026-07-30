package org.example;

public class Circle extends Shape implements Drawable {
    @Override
    public String getName() {
        return "Circle";
    }

    public void draw() {
        System.out.println("Circle was drawn");
    }
}