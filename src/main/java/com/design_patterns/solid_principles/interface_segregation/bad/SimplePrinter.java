package com.design_patterns.solid_principles.interface_segregation.bad;

interface Printer{
    void printDocument();
    void scanDocument();
    void faxDocument();
}

/*
    SimplePrinter has the job to only print the document.
    But here it is forced to implement unnecessary methods which are not relevant to SimplePrinter.
    This violates "Interface Segregation"
 */
public class SimplePrinter implements Printer{
    @Override
    public void printDocument() {
        System.out.println("Printing Document....");
    }

    @Override
    public void scanDocument() {
        //No use here
    }

    @Override
    public void faxDocument() {
        //No use here
    }

    public static void main(String[] args) {
        SimplePrinter printer = new SimplePrinter();
        printer.printDocument();
    }
}
