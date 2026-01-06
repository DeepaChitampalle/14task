package org.example.lamda;
import java.util.*;
public class FindMaximum {
        public static void main(String[] args) {

            List<Integer> numbers = Arrays.asList(10, 45, 22, 60, 35);

            int max = numbers.stream()
                    .max(Integer::compareTo)
                    .get();

            System.out.println("Maximum Number: " + max);
        }
}



