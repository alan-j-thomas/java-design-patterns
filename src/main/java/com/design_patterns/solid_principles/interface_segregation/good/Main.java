package com.design_patterns.solid_principles.interface_segregation.good;

/*
    Here, the interfaces are segregated now. It can be adapted for a particular functionality and also
    doesn't force the client to implement unnecessary methods
 */

interface Printer{
    void printDocument();
}
interface Scanner{
    void scanDocument();
}
interface Fax{
    void faxDocument();
}

class SimplePrinter implements Printer{

    @Override
    public void printDocument() {
        System.out.println("Printing Document.....");
    }
}

class MultiFunctionalPrinter implements Printer, Scanner, Fax{

    @Override
    public void faxDocument() {
        System.out.println("Faxing the Document..");
    }

    @Override
    public void printDocument() {
        System.out.println("Printing the Document...");
    }

    @Override
    public void scanDocument() {
        System.out.println("Scanning the Document..");
    }
}
public class Main {

    public static void main(String[] args) {
        SimplePrinter printer = new SimplePrinter();
        printer.printDocument();

        MultiFunctionalPrinter multiFunctionalPrinter = new MultiFunctionalPrinter();
        multiFunctionalPrinter.faxDocument();
        multiFunctionalPrinter.scanDocument();
    }


}
