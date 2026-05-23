package com.design_patterns.solid_principles.openclosed;

//To add a new functionality like division or multiplication, the class needs to modified
public class BadCalculator {

    public int calculateNumber(int a, int b, String type){
        int res = 0;
        switch (type){
            case "add":
                res = a + b;
            case "sub":
                res = a - b;
        }

        return res;
    }
}
