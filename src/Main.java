import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter value 1: ");
        int value1 = scanner.nextInt();
        System.out.println("Enter value 2: ");
        int value2 = scanner.nextInt();
        System.out.println("Enter value 3: ");
        int value3 = scanner.nextInt();
        System.out.println("Enter value 4: ");
        int value4 = scanner.nextInt();
        System.out.println("Enter value 5: ");
        int value5 = scanner.nextInt();

        int [] array = {value1, value2,value3, value4, value5};
        int [] result = Algorithms.findMax(array);

        System.out.println("The maxValue is: " + result[0]);
        System.out.println("Index of maxValue is: " + result[1]);

        System.out.println("Enter target: ");
        int target = scanner.nextInt();

        Algorithms.PairSum(array, target);

    }
}
