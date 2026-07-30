package org.example;

public class Quad extends Shape implements Drawable {
    @Override
    public String getName() {
        return "Quad";
    }
    
    public void draw() {
        System.out.println("Quad was drawn");
    }
}