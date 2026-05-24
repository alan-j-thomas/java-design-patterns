package com.design_patterns.solid_principles.liskov_substitution.bad;

public class Rectangle {

    int width;
    int height;

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getArea(){
        return width * height;
    }
}
