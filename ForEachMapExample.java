package org.example.lamda;
import java.util.*;
public class ForEachMapExample {
        public static void main(String[] args) {

            Map<Integer, String> map = new HashMap<>();
            map.put(101, "Deepa");
            map.put(102, "Ravi");
            map.put(103, "Neha");

            map.forEach((key, value) ->
                    System.out.println("Key: " + key + ", Value: " + value));
        }
}


