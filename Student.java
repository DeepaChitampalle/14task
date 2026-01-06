package org.example.lamda;
import java.util.function.Supplier;
public class Student {
        Student() {
            System.out.println("Student object created");
        }
        public static void main(String[] args) {
            Supplier<Student> s = Student::new;
            Student student = s.get();
        }
}


