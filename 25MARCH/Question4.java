import java.util.*;

public class Question4 {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Banana", "Apricot", "Avocado", "Cherry", "Ape");
        
        System.out.println("First 3 strings starting with 'A' (sorted):");
        fruits.stream()
                .filter(s -> s.startsWith("A"))
                .sorted()
                .limit(3)
                .forEach(System.out::println);
    }
}
