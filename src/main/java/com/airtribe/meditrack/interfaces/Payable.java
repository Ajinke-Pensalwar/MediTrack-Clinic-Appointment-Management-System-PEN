package com.airtribe.meditrack.interfaces;

public interface Payable {

    double calculateAmount();

    default void printBill() {
        System.out.println("Bill Generated");
    }
}
