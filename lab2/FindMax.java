import java.util.Scanner;

/**
 * FindMax.java
 *
 * Interactive program that reads an array of integers from the user
 * and determines the maximum value together with the index at which
 * it occurs.
 *
 * Algorithm: Linear Search
 * Time Complexity: O(n) — every element is inspected exactly once.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Guard against invalid input
        while (size <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            size = scanner.nextInt();
        }

        int[] array = new int[size];

        // Step 2: Populate the array with user input
        System.out.println("\nEnter " + size + " integer value(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        // Step 3: Linear search for the maximum value and its index
        int maxValue = array[0];
        int maxIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i];
                maxIndex = i;
            }
        }

        // Step 4: Display results in a clear, professional format
        System.out.println("\n===================================");
        System.out.println("           RESULTS SUMMARY         ");
        System.out.println("===================================");
        System.out.print("Array Elements: [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        System.out.println("Maximum Value : " + maxValue);
        System.out.println("Found at Index: " + maxIndex);
        System.out.println("===================================");

        scanner.close();
    }
}
