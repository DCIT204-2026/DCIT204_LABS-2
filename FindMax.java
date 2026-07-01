import java.util.Scanner;

/**
 * DCIT 204 - Lab 2, Task 1
 * Interactive Find Maximum Algorithm
 *
 * Prompts the user for an array of integers, then scans through
 * the array to determine the maximum value and the index at which
 * it occurs.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        // Basic validation so the program doesn't crash on bad input
        while (n <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            n = scanner.nextInt();
        }

        int[] arr = new int[n];

        // Step 2: Get each element from the user
        System.out.println("Enter " + n + " integer values:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // Step 3: Linear scan to find the maximum value and its index
        int maxValue = arr[0];
        int maxIndex = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxValue = arr[i];
                maxIndex = i;
            }
        }

        // Step 4: Display the results
        System.out.println("\n===== Find Maximum Results =====");
        System.out.print("Array: [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        System.out.println("Maximum Value : " + maxValue);
        System.out.println("Found at Index: " + maxIndex);
        System.out.println("=================================");

        scanner.close();
    }
}
