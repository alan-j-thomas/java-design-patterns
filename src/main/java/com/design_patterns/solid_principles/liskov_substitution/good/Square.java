package com.design_patterns.solid_principles.liskov_substitution.good;

public class Square implements Shape{

    private final int side;

    public Square(int side) {
        this.side = side;
    }

    @Override
    public int getArea() {
        return side * side;
    }
}
