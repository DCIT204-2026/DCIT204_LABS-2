import java.util.Scanner;

/**
 * PairSum.java
 *
 * Task 2: Interactive Pair Sum (Brute Force Search)
 *
 * Reads an array of integers and a target sum from the user, then uses
 * a brute-force nested loop to search for a unique pair of numbers
 * whose sum equals the target value.
 *
 * Time Complexity: O(n^2) - every pair (i, j) with j > i is checked,
 * which results in roughly n*(n-1)/2 comparisons in the worst case.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Prompt the user for the array size
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Step 2: Accept each array element from the user
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element at index " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3: Prompt the user to enter a Target Sum
        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        // Step 4: Brute Force (Nested Loop) search for a matching pair
        boolean pairFound = false;

        for (int i = 0; i < numbers.length && !pairFound; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    // Step 5: Display indices, values, and the equation
                    System.out.println("\n----- Result -----");
                    System.out.println("Pair found!");
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Values: " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    System.out.println("-------------------");
                    pairFound = true;
                    break;
                }
            }
        }

        // Step 6: If no pair exists, print an appropriate message
        if (!pairFound) {
            System.out.println("\n----- Result -----");
            System.out.println("No pair of numbers in the array sums to " + target + ".");
            System.out.println("-------------------");
        }

        scanner.close();
    }
}
