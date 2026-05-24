package com.design_patterns.solid_principles.liskov_substitution.bad;

public class Square extends Rectangle{

    public void setWidth(int width) {
        this.width = width;
        this.height = width;
    }

    public void setHeight(int height) {
        this.height = height;
        this.width = width;
    }
}
