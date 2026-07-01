import java.util.Scanner;

/**
 * FindMax.java
 *
 * Interactive program that finds the maximum value in an array
 * and the index at which it occurs.
 *
 * Algorithm: Linear Search
 * Time Complexity: O(n) — each element is visited exactly once.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Basic validation to avoid an empty or invalid array
        while (size <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            size = scanner.nextInt();
        }

        // Step 2: Create the array
        int[] numbers = new int[size];

        // Step 3: Collect array elements from the user
        System.out.println("Enter " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 4: Search for the maximum value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // Step 5: Display the results in a clear, professional format
        System.out.println("\n==================== RESULTS ====================");
        System.out.println("Array Entered      : " + arrayToString(numbers));
        System.out.println("Maximum Value       : " + maxValue);
        System.out.println("Index of Maximum    : " + maxIndex);
        System.out.println("===================================================");

        scanner.close();
    }

    /**
     * Helper method to format an array nicely for display.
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
