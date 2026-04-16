import java.util.*;
import java.util.stream.Collectors;

class Student {
    String name;
    int attendance;
    int marks;

    public Student(String name, int attendance, int marks) {
        this.name = name;
        this.attendance = attendance;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (Attendance: " + attendance + "%, Marks: " + marks + ")";
    }
}

public class Question1 {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Hemank", 70, 85),
            new Student("Abhishek", 55, 90),
            new Student("Devansh", 80, 35),
            new Student("Ayushman Singh", 95, 95)
        );

        System.out.println("Students with attendance > 60%:");
        students.stream()
                .filter(s -> s.attendance > 60)
                .forEach(System.out::println);

        List<Integer> numbers = Arrays.asList(10, 55, 20, 75, 30, 90, 45);
        long count = numbers.stream()
                .filter(n -> n > 50)
                .count();
        System.out.println("\nCount of numbers > 50: " + count);
    }
}
