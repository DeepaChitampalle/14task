package org.example.lamda;
import java.util.function.Function;
public class InstanceMethodReference {
        public String convertToUpper(String name) {
            return name.toUpperCase();
        }
        public static void main(String[] args) {

            InstanceMethodReference obj =new InstanceMethodReference();

            Function<String, String> f = obj::convertToUpper;

            System.out.println(f.apply("deepa"));
        }
}


