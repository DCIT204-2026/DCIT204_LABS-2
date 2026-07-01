import java.util.Scanner;

/**
 * DCIT 204 - Lab 2 - Task 2
 * PairSum.java
 *
 * This program:
 *  1. Asks the user for the size of an array.
 *  2. Asks the user to enter each element of the array.
 *  3. Asks the user for a target sum.
 *  4. Uses a brute-force (nested loop) search to find a pair of elements
 *     that add up to the target sum.
 *  5. Prints the indices, values, and equation if a pair is found;
 *     otherwise reports that no such pair exists.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Ask for the size of the array
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        while (size <= 1) {
            System.out.print("Array size must be greater than 1 (need at least 2 elements). Please enter again: ");
            size = scanner.nextInt();
        }

        int[] numbers = new int[size];

        // Step 2: Ask the user to enter each element
        System.out.println("Enter " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element[" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3: Ask for the target sum
        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        // Step 4: Brute-force search using nested loops
        boolean found = false;
        int firstIndex = -1;
        int secondIndex = -1;

        for (int i = 0; i < numbers.length && !found; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break;
                }
            }
        }

        // Step 5: Print the results
        System.out.println("\n--- Results ---");
        if (found) {
            System.out.println("Pair found at indices " + firstIndex + " and " + secondIndex + ".");
            System.out.println("Values: " + numbers[firstIndex] + " and " + numbers[secondIndex]);
            System.out.println("Equation: " + numbers[firstIndex] + " + " + numbers[secondIndex]
                    + " = " + target);
        } else {
            System.out.println("No pair of elements adds up to " + target + ".");
        }

        scanner.close();
    }
}
