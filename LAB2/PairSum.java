import java.util.Scanner;

/**
 * PairSum.java
 *
 * Interactive program that reads an array of integers and a target sum
 * from the user, then uses the Brute Force (Nested Loop) algorithm to
 * search for a unique pair of numbers whose sum equals the target.
 *
 * Algorithm: Brute Force Nested Loop Search
 * Time Complexity: O(n^2) — every possible pair of elements is checked.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        while (size <= 1) {
            System.out.print("Array size must be at least 2. Please enter again: ");
            size = scanner.nextInt();
        }

        int[] array = new int[size];

        // Step 2: Populate the array with user input
        System.out.println("\nEnter " + size + " integer value(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        // Step 3: Get the target sum
        System.out.print("\nEnter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 4: Brute Force (Nested Loop) search for a matching pair
        boolean found = false;
        int firstIndex = -1, secondIndex = -1;

        for (int i = 0; i < array.length && !found; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break;
                }
            }
        }

        // Step 5: Display results in a clear, professional format
        System.out.println("\n===================================");
        System.out.println("           RESULTS SUMMARY         ");
        System.out.println("===================================");
        System.out.print("Array Elements: [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        System.out.println("Target Sum    : " + target);

        if (found) {
            System.out.println("Pair Found    : Yes");
            System.out.println("Index 1       : " + firstIndex + " (Value: " + array[firstIndex] + ")");
            System.out.println("Index 2       : " + secondIndex + " (Value: " + array[secondIndex] + ")");
            System.out.println("Equation      : " + array[firstIndex] + " + " + array[secondIndex]
                    + " = " + target);
        } else {
            System.out.println("Pair Found    : No");
            System.out.println("No pair of elements in the array sums to " + target + ".");
        }
        System.out.println("===================================");

        scanner.close();
    }
}
