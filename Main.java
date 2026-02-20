import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {


            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

            System.out.println("Original List: " + numbers);
            System.out.println("Even Numbers List: " + EvenNumberFilter.filterEvenNumbers(numbers));


            List<Integer> emptyList = new ArrayList<>();

            System.out.println("\nOriginal List: " + emptyList);
            System.out.println("Even Numbers List: " + EvenNumberFilter.filterEvenNumbers(emptyList));


            List<Integer> oddNumbers = Arrays.asList(1, 3, 5, 7);

            System.out.println("\nOriginal List: " + oddNumbers);
            System.out.println("Even Numbers List: " + EvenNumberFilter.filterEvenNumbers(oddNumbers));
        }
    }
