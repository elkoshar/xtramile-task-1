import java.util.Arrays;
import java.util.List;

public class MaxSum {
   public static int findMaxSum(List<Integer> numbers) {
     
        int max1 = 0;
        int max2 = 0;

        for (int num : numbers) {
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }

        return max1 + max2;
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(5, 9,7, 11);
        int result = findMaxSum(input);
        
        System.out.println("Input: " + input);
        System.out.println("Max Sum of Elements: " + result);
    }
    
}
