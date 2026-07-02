import java.util.Scanner;

/**
 * PairSum.java
 *
 * Interactive program that searches for a unique pair of numbers in an
 * array whose sum equals a user-specified target value.
 *
 * Algorithm: Brute Force (Nested Loop) Search
 * Time Complexity: O(n^2) - every pair (i, j) with i < j is checked.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the number of elements from the user
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        while (n <= 0) {
            System.out.print("Array size must be positive. Please enter again: ");
            n = scanner.nextInt();
        }

        // Step 2: Create the array
        int[] arr = new int[n];

        // Step 3: Collect array elements from the user
        System.out.println("Enter " + n + " integer elements:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // Step 4: Get the target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 5: Brute Force (Nested Loop) Search
        boolean found = false;

        for (int i = 0; i < n && !found; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("\n----- RESULTS -----");
                    System.out.println("Pair Found!");
                    System.out.println("Index 1: " + i + "  -> Value: " + arr[i]);
                    System.out.println("Index 2: " + j + "  -> Value: " + arr[j]);
                    System.out.println("Equation: " + arr[i] + " + " + arr[j] + " = " + target);
                    System.out.println("--------------------");
                    found = true;
                    break;
                }
            }
        }

        // Step 6: No pair found
        if (!found) {
            System.out.println("\nNo pair of elements in the array sums to " + target + ".");
        }

        scanner.close();
    }
}
