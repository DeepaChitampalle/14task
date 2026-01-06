package org.example.lamda;
import java.util.Optional;
public class OrElseExample {
        public static void main(String[] args) {

            Optional<String> name = Optional.ofNullable(null);


            String value1 = name.orElse("Default Name");
            System.out.println(value1);

            String value2 = name.orElseThrow(
                    () -> new RuntimeException("Value not found"));
        }
}


