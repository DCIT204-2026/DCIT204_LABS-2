import java.util.Scanner;

/**
 * Task 1: Interactive Find Maximum Algorithm
 *
 * Prompts the user for an array of integers, then searches through the
 * array to find the maximum value and the index at which it occurs.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompt the user for the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        while (n <= 0) {
            System.out.print("Array size must be positive. Please enter again: ");
            n = scanner.nextInt();
        }

        // 2. Create an integer array of that size
        int[] arr = new int[n];

        // 3. Prompt the user to enter each array element
        System.out.println("Enter " + n + " integer element(s):");
        for (int i = 0; i < n; i++) {
            System.out.print("  Element[" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // 4. Search through the array for the maximum value and its index
        int maxValue = arr[0];
        int maxIndex = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxValue = arr[i];
                maxIndex = i;
            }
        }

        // 5. Display the results in a clear, professional format
        System.out.println();
        System.out.println("===== Find Maximum: Results =====");
        System.out.print("Array contents: [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        System.out.println("Maximum value : " + maxValue);
        System.out.println("Found at index: " + maxIndex);
        System.out.println("==================================");

        scanner.close();
    }
}
