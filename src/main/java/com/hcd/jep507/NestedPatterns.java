package com.hcd.jep507;

public class NestedPatterns {

    record Age(int years) {}
    record Wine(String name, Age age) {}

    void analyze(Object value) {
        IO.println("Analyzing - " + value);

        if (value instanceof Wine(String name, Age(int years))) {
            IO.println("Wine: " + name + " (" + years + " years old)");
        } else {
            IO.println("Not a wine");
        }
    }

    void main() {
        var value1 = new Wine("Merlot", new Age(10));
        analyze(value1);

        var value2 = "Cabernet Sauvignon";
        analyze(value2);
    }
}
