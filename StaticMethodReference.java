package org.example.lamda;
import java.util.function.Predicate;
public class StaticMethodReference {
        public static boolean isEven(int n) {
            return n % 2 == 0;
        }

        public static void main(String[] args) {

            Predicate<Integer> p = n -> isEven(n);

            System.out.println(p.test(10));
            System.out.println(p.test(5));
        }
}


