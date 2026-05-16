package org.example;

public class Main {
    public static void main(String[] args) {
        ShapePrinter shapePrinter = new ShapePrinter();

        Shape circle = new Circle();
        Shape quad = new Quad();
        Shape triangle = new Triangle();
        Shape pentagon = new Pentagon();
        Shape rectangle = new Rectangle();

        Shape[] shapes = {circle, quad, triangle, pentagon, rectangle};

        for (Shape shape : shapes) {
            shapePrinter.printName(shape);

            if (shape instanceof Drawable) {
                Drawable drawableShape = (Drawable) shape;
                drawableShape.draw();
            }
        }
    }
}
