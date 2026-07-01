import java.util.Scanner;

/**
 * DCIT 204 - Lab 2
 * Task 2: Interactive Pair Sum (Brute Force)
 *
 * This program prompts the user to enter an array of integers and a target sum,
 * then uses a brute-force nested loop to search for a pair of distinct elements
 * whose values add up to the target.
 *
 * Time Complexity: O(n²) - nested loop over all unique pairs
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get array size from user
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        // Step 2: Collect each element from the user
        int[] array = new int[size];
        System.out.println("Enter " + size + " integer(s), one per line:");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        // Step 3: Get the target sum from the user
        System.out.print("\nEnter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 4: Brute-force search for a matching pair
        boolean found = false;

        outer:
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    // Step 5: Display results when a pair is found
                    System.out.println("\n--- Pair Found ---");
                    System.out.println("Index  : [" + i + "] and [" + j + "]");
                    System.out.println("Values : " + array[i] + " and " + array[j]);
                    System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + target);
                    found = true;
                    break outer;
                }
            }
        }

        // Step 6: Notify user if no pair was found
        if (!found) {
            System.out.println("\nNo pair found that adds up to " + target + ".");
        }

        scanner.close();
    }
}
