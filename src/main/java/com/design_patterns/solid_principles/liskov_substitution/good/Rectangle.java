package com.design_patterns.solid_principles.liskov_substitution.good;

public class Rectangle implements Shape{

    private final int width;
    private final int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public int getArea() {
        return height * width;
    }
}
