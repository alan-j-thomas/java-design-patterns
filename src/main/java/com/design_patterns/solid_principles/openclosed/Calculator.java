package com.design_patterns.solid_principles.openclosed;

/*
    Now there is no need to modify in the whole class.
    The operation will be automatically picked up since we have implementations for the
    Operation interface
 */

public class Calculator {

    public int calculateNumber(int num1, int num2, Operation operation){
        return operation.perform(num1, num2);
    }
}
