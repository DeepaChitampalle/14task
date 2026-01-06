package org.example.lamda;

public class RunnableExample {
        public static void main(String[] args) {

            Runnable r = () -> System.out.println("Thread is running using lambda");

            Thread t = new Thread(r);
            t.start();
        }
}


