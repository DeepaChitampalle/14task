package org.example.lamda;
@FunctionalInterface
interface Add {
    int sum(int a, int b);
}

public class AddExample {
        public static void main(String[] args) {
            Add add = (a, b) -> a + b;

            System.out.println("Sum = " + add.sum(10, 20));
        }
}


