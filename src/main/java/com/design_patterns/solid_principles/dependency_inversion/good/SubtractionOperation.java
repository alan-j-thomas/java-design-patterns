package com.design_patterns.solid_principles.dependency_inversion.good;

public class SubtractionOperation implements CalculateOperation{
    @Override
    public int calculate(int a, int b) {
        return a - b;
    }
}
