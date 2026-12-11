package org.hcl.hrms.Task3;

public class MachineScannerAndPrinter implements Printer,Scanner{
    @Override
    public void print() {
        System.out.println("machine can print");
    }

    @Override
    public void scan() {
        System.out.println("scan can print");
    }
}
