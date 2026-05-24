package com.design_patterns.solid_principles.liskov_substitution.good;

/*
    Here we used Composition instead of Inheritance to adhere with Liskov Principle
 */
public class Main {
    public static void main(String[] args) {

        Shape rectangle = new Rectangle(2, 5);
        Shape square = new Square(4);

        System.out.println("Area of Rectangle: " + rectangle.getArea());
        System.out.println("Area of Square: " + square.getArea());


    }
}
