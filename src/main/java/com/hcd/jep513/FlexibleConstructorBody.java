package com.hcd.jep513;

public class FlexibleConstructorBody {

    static class Vehicle {

        private final long length;

        Vehicle(long length) {
            if (length < 0) {
                throw new IllegalArgumentException("Length must be positive");
            }
            this.length = length;
        }

        Vehicle(double length) {
            long round = Math.round(length);
            this(round);
        }

        public long length() {
            return length;
        }
    }

    static class Car extends Vehicle {

        private final int wheels;

        Car(double length, int wheels) {
            if (wheels < 0) {
                throw new IllegalArgumentException("Wheels must be positive");
            }
            super(length);
            this.wheels = wheels;
        }

        public int wheels() {
            return wheels;
        }
    }

    record Moto(long length, int wheels) {
        Moto {
            if (length < 0) {
                throw new IllegalArgumentException("Length must be positive");
            }
            if (wheels < 0) {
                throw new IllegalArgumentException("Wheels must be positive");
            }
        }

        Moto(double length, int wheels) {
            long round = Math.round(length);
            this(round, wheels);
        }
    }

    enum Bike {
        CITY(12),
        MOUNTAIN("10");

        private final int weight;

        Bike(int weight) {
            if (weight < 0) {
                throw new IllegalArgumentException("Weight must be positive");
            }
            this.weight = weight;
        }

        Bike(String description) {
            int weight = Integer.parseInt(description);
            this(weight);
        }

        public int weight() {
            return weight;
        }
    }

    void main() {
        var car = new Car(4.6d, 4);
        IO.println("Car is about " + car.length() +
                " meters long and has " + car.wheels() + " wheels.");

        var moto1 = new Moto(3, 2);
        IO.println("Moto 1 is about " + moto1.length() +
                " meters long and has " + moto1.wheels() + " wheels.");

        var moto2 = new Moto(2.1d, 2);
        IO.println("Moto 2 is about " + moto2.length() +
                " meters long and has " + moto2.wheels() + " wheels.");

        IO.println("Bike is " + Bike.MOUNTAIN.weight() + " kg heavy.");
    }
}
