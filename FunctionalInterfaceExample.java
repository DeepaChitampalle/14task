package org.example.lamda;

public class FunctionalInterfaceExample {
        @FunctionalInterface
        interface Calculator {
            int operate(int a, int b);
        }
        public static void calculate(int x, int y, Calculator c) {
            int result = c.operate(x, y);
            System.out.println("Result = " + result);
        }
        public static void main(String[] args) {
            calculate(10, 20, (a, b) -> a + b);
            calculate(20, 10, (a, b) -> a - b);
            calculate(5, 4, (a, b) -> a * b);
        }
}


