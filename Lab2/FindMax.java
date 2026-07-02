import java.util.Scanner;

/**
 * FindMax.java
 *
 * Interactive program that finds the maximum value in an array
 * and the index at which it occurs.
 *
 * Algorithm: Linear Scan
 * Time Complexity: O(n) - each element is visited exactly once.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the number of elements from the user
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        // Basic validation
        while (n <= 0) {
            System.out.print("Array size must be positive. Please enter again: ");
            n = scanner.nextInt();
        }

        // Step 2: Create the array
        int[] arr = new int[n];

        // Step 3: Collect array elements from the user
        System.out.println("Enter " + n + " integer elements:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // Step 4: Search for the maximum value and its index
        int maxValue = arr[0];
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            if (arr[i] > maxValue) {
                maxValue = arr[i];
                maxIndex = i;
            }
        }

        // Step 5: Display results
        System.out.println("\n----- RESULTS -----");
        System.out.print("Array: [");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i < n - 1) System.out.print(", ");
        }
        System.out.println("]");
        System.out.println("Maximum Value : " + maxValue);
        System.out.println("Found at Index: " + maxIndex);
        System.out.println("--------------------");

        scanner.close();
    }
}
