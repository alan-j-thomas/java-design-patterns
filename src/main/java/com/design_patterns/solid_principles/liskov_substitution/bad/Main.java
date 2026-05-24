package com.design_patterns.solid_principles.liskov_substitution.bad;

/*
    The Square class does not behave like Rectangle class while setting the height and width.
    This violates the Liskov Substitution principle
 */

public class Main {

    public static void main(String[] args) {

        Rectangle rectangle = new Rectangle();
        rectangle.setWidth(2);
        rectangle.setHeight(3);
        System.out.println("Area of Rectangle: " + rectangle.getArea());

        Square square = new Square();
        square.setWidth(2);
        System.out.println("Area of Square: " + square.getArea());
    }
}
