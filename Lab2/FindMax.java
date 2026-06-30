import java.util.Scanner;

/**
 * FindMax.java
 *
 * Task 1: Interactive Find Maximum Algorithm
 *
 * Reads an array of integers from the user and finds:
 *   - The maximum value in the array
 *   - The index at which the maximum value occurs
 *
 * Time Complexity: O(n) - the array is scanned exactly once.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Prompt the user to enter the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Step 2: Create an integer array of that size
        int[] numbers = new int[size];

        // Step 3: Prompt the user to enter each array element one at a time
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element at index " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Step 4: Search through the array to find the maximum value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // Step 5: Display the results in a clear and professional format
        System.out.println("\n----- Result -----");
        System.out.println("Array entered: " + arrayToString(numbers));
        System.out.println("Maximum value: " + maxValue);
        System.out.println("Found at index: " + maxIndex);
        System.out.println("-------------------");

        scanner.close();
    }

    /**
     * Helper method to format the array nicely for display.
     */
    private static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
