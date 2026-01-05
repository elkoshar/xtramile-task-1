import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UniqueNumbers {
    
    public static List<Integer> findUniqueNumbers(List<Integer> numbers) {
        Map<Integer, Integer> count = new HashMap<>();
        
        for (Integer num : numbers) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        
        List<Integer> result = new ArrayList<>();
        for (Integer num : numbers) {
            if (count.get(num) == 1) {
                result.add(num);
            }
        }
        
        return result;
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 1, 3);
        List<Integer> result = findUniqueNumbers(input);
        
        System.out.println("Input: " + input);
        System.out.println("Unique Numbers: " + result);
    }
}