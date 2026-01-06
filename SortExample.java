package org.example.lamda;
import java.util.*;
public class SortExample {

        public static void main(String[] args) {

            List<String> names = Arrays.asList("Deepa", "Amit", "Ravi", "Neha");

            Collections.sort(names, (s1, s2) -> s1.compareTo(s2));

            System.out.println(names);
        }
}



