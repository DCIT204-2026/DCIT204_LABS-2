package Lab2;

import java.util.Scanner;

/**
 * DCIT 204 - Lab 2, Task 1
 * Interactive Find Maximum Algorithm
 *
 * Reads an array of integers from the user, then finds and displays
 * the maximum value in the array along with the index at which it occurs.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Guard against invalid (non-positive) array sizes
        while (size <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            size = scanner.nextInt();
        }

        // Step 2: Create the array
        int[] numbers = new int[size];

        // Step 3: Collect each element from the user
        System.out.println("Enter " + size + " integer value(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 4: Search through the array for the maximum value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // Step 5: Display the results in a clear, professional format
        System.out.println("\n--- Find Maximum: Results ---");
        System.out.print("Array entered: [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        System.out.println("Maximum value: " + maxValue);
        System.out.println("Found at index: " + maxIndex);
        System.out.println("------------------------------");

        scanner.close();
    }
}