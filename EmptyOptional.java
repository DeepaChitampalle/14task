package org.example.lamda;
import java.util.Optional;
public class EmptyOptional {
        public static void main(String[] args) {

            Optional<String> name = Optional.empty();

            if (name.isPresent()) {
                System.out.println(name.get());
            } else {
                System.out.println("No value present");
            }
        }
}


