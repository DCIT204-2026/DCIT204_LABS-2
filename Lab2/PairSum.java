import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ask for the array size
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        // Create the array
        int[] numbers = new int[size];

        // Read array elements
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Ask for the target sum
        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        boolean found = false;

        // Brute-force pair search
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\n===== Pair Found =====");
                    System.out.println("Index 1: " + i + " (Value: " + numbers[i] + ")");
                    System.out.println("Index 2: " + j + " (Value: " + numbers[j] + ")");
                    System.out.println(numbers[i] + " + " + numbers[j] + " = " + target);
                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("\nNo pair found whose sum equals " + target + ".");
        }

        scanner.close();
    }
}