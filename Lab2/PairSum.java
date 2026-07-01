import java.util.Scanner;

/**
 * PairSum.java
 *
 * Interactive program that searches for a unique pair of numbers
 * in an array whose sum equals a user-specified target value.
 *
 * Algorithm: Brute Force (Nested Loop) Search
 * Time Complexity: O(n^2) — every pair of elements is checked.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        while (size <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            size = scanner.nextInt();
        }

        // Step 2: Create the array
        int[] numbers = new int[size];

        // Step 3: Collect array elements from the user
        System.out.println("Enter " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 4: Get the target sum from the user
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 5: Brute Force (Nested Loop) search for a matching pair
        boolean pairFound = false;

        for (int i = 0; i < numbers.length && !pairFound; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\n==================== RESULT ====================");
                    System.out.println("Pair Found!");
                    System.out.println("Index " + i + " (Value = " + numbers[i] + ")");
                    System.out.println("Index " + j + " (Value = " + numbers[j] + ")");
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    System.out.println("==================================================");
                    pairFound = true;
                    break;
                }
            }
        }

        // Step 6: Handle the case where no pair was found
        if (!pairFound) {
            System.out.println("\n==================== RESULT ====================");
            System.out.println("No pair of elements in the array sums to " + target + ".");
            System.out.println("==================================================");
        }

        scanner.close();
    }
}
