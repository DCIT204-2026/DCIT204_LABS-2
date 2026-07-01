import java.util.Scanner;

/**
 * DCIT 204 - Lab 2 - Task 1
 * FindMax.java
 *
 * This program:
 *  1. Asks the user for the size of an array.
 *  2. Asks the user to enter each element of the array.
 *  3. Finds the maximum value in the array and its index.
 *  4. Prints the results clearly.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Ask for the size of the array
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Basic validation: array must have at least one element
        while (size <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            size = scanner.nextInt();
        }

        int[] numbers = new int[size];

        // Step 2: Ask the user to enter each element
        System.out.println("Enter " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element[" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3: Find the maximum value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // Step 4: Print the results
        System.out.println("\n--- Results ---");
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

        scanner.close();
    }
}
