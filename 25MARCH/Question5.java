import java.util.*;
import java.util.stream.Collectors;

public class Question5 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 9, 2, 5, 1, 8, 3, 8);
        
        List<Integer> result = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
                
        System.out.println("Distinct numbers in descending order: " + result);
    }
}
