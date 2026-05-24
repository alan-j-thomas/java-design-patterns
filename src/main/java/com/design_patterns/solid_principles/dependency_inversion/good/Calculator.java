package com.design_patterns.solid_principles.dependency_inversion.good;

/*
    Here, the dependency on the low level modules is removed. Hence, it adheres to the principle
 */
public class Calculator {

    public int calculate(int a, int b, CalculateOperation calculateOperation){
        return calculateOperation.calculate(a, b);
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        CalculateOperation addOperation = new AddOperation();
        System.out.println(calculator.calculate(5, 5, addOperation));
    }
}
