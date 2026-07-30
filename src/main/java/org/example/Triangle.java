package org.example;

public class Triangle extends Shape implements Drawable {
    @Override
    public String getName() {
        return "Triangle";
    }

    public void draw() {
        System.out.println("Triangle was drawn");
    }
}