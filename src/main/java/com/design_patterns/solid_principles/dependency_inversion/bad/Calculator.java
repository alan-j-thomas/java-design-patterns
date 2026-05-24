package com.design_patterns.solid_principles.dependency_inversion.bad;

/*
    We can see that the high level module (Calculator) is highly dependent on low level modules
    (AddOperation & SubtractionOperation). This breaks the Dependency Inversion principle
 */
public class Calculator {

    public int calculate(int a, int b, String operation){
        int res = 0;
        switch (operation){
            case "add":
                AddOperation addOperation = new AddOperation();
                res = addOperation.add(a, b);
                break;
            case "sub":
                SubtractionOperation subtractionOperation = new SubtractionOperation();
                res = subtractionOperation.subtract(a, b);
                break;
        }
        return res;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.calculate(1, 2, "add"));
    }
}
