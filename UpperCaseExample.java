package org.example.lamda;
import java.util.*;
public class UpperCaseExample {
        public static void main(String[] args) {

            List<String> names = Arrays.asList("deepa", "niku", "ravi", "neha");

            names.stream()
                    .map(String::toUpperCase)
                    .forEach(System.out::println);
        }
}


