package org.example;

public class Pentagon extends Shape implements Drawable{
    @Override
    public String getName() {
        return "Pentagon";
    }
    
    public void draw() {
        System.out.println("Pentagon was drawn");
    }
}