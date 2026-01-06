package org.example.lamda;
import java.util.*;
public class FilterEvenNumber {
        public static void main(String[] args) {

            List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30);

            numbers.stream()
                    .filter(n -> n % 2 == 0)
                    .forEach(System.out::println);
        }
}


