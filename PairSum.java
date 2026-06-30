import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the number of elements in the array: ");
            int size = scanner.nextInt();

            while (size <= 0) {
                System.out.print("Array size must be positive. Please enter again: ");
                size = scanner.nextInt();
            }

            int[] numbers = new int[size];

            System.out.println("Enter " + size + " integer values:");
            for (int i = 0; i < size; i++) {
                System.out.print("Element [" + i + "]: ");
                numbers[i] = scanner.nextInt();
            }

            System.out.print("Enter the Target Sum: ");
            int target = scanner.nextInt();

            boolean pairFound = false;

            // Brute Force (Nested Loop) search - O(n^2)
            for (int i = 0; i < numbers.length && !pairFound; i++) {
                for (int j = i + 1; j < numbers.length; j++) {
                    if (numbers[i] + numbers[j] == target) {
                        System.out.println("\n--- Pair Sum Results ---");
                        System.out.println("Pair Found!");
                        System.out.println("Index 1: " + i + " -> Value: " + numbers[i]);
                        System.out.println("Index 2: " + j + " -> Value: " + numbers[j]);
                        System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                        System.out.println("------------------------");
                        pairFound = true;
                        break;
                    }
                }
            }

            if (!pairFound) {
                System.out.println("\nNo pair was found that sums to " + target + ".");
            }
        }
    }
}