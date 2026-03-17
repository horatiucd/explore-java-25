package com.hcd.jep507;

public class PrimitivePatterns {

    void main() {
        Number doubleBoxed = 3.99;

        if (doubleBoxed instanceof int i) {
            IO.println("'num' fits in int: " + i);
        } else {
            IO.println("'num' does NOT fit losslessly in int (value=" + doubleBoxed + ")");
        }

        IO.println(describe(Byte.MAX_VALUE));
        IO.println(describe(Short.MAX_VALUE));
        IO.println(describe(42));
        IO.println(describe(Integer.MAX_VALUE));
        IO.println(describe(Long.MAX_VALUE));
        IO.println(describe(3.14f));
        IO.println(describe(2.718281828459045));
    }

    static String describe(Number n) {
        return switch (n) {
            case byte b -> n + " fits in byte → " + b;
            case short s -> n + " fits in short → " + s;
            case int i -> n + " fits in int → " + i;
            case long l -> n + " fits in long → " + l;
            case float f -> n + " fits in float → " + f;
            case double d -> n + " fits in double → " + d;
            case null, default -> n + " unknown numeric type";
        };
    }
}
