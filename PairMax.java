
import java.util.Scanner;

public class PairMax {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the array size: ");
        int arrayLength = input.nextInt();

        int[] array = new int[arrayLength];

        for (int i = 0; i < arrayLength; i++) {
            System.out.println("Enter number" + i + ": ");
            array[i] = input.nextInt();
        }

        System.out.print("Enter Target: ");
        int target = input.nextInt();

        boolean found = false;

        for (int i = 0; i < arrayLength && !found; i++) {
            for (int j = i + 1; j < arrayLength; j++) {
                if (array[i] + array[j] == target) {
                    System.out.println("Pair found!");
                    System.out.println(array[i] + " found on index: " + i + ", " + array[j] + " found on index: " + j);
                    System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + target);
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            System.out.println("No pair found that sums to " + target);
        }
        input.close();
    }
}
