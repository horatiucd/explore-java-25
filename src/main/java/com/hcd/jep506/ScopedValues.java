package com.hcd.jep506;

public class ScopedValues {

    static final ScopedValue<User> USER = ScopedValue.newInstance();

    record User(int id, String name) {}

    static void handleFurther() {
        IO.println("handleFurther - start for " + USER.get());

        ScopedValue.where(USER, new User(2, "AD"))
                .run(() -> {
                    IO.println("handleFurther - something specific for " + USER.get());
                });

        IO.println("handleFurther - finished for " + USER.get());
    }

    static void handle() {
        IO.println("handle - start for " + USER.get());
        handleFurther();
        IO.println("handle - finished for " + USER.get());
    }

    void main() {
        ScopedValue.where(USER, new User(1, "HCD"))
                .run(() -> {
                    IO.println("main - before handling - " + USER.get());
                    handle();
                    IO.println("main - after handling - " + USER.get());
                });
        //handle();
    }
}
