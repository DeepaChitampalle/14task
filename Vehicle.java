package org.example.lamda;

public interface Vehicle {
    default void start() {
        System.out.println("Vehicle is starting");
    }
    static void serviceInfo() {
        System.out.println("Vehicle service every 6 months");
    }
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car is starting with key");
    }
}
