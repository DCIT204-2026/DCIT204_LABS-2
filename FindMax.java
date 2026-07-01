import java.util.Scanner;

/**
 * DCIT 204 - Lab 2
 * Task 1: Interactive Find Maximum Algorithm
 *
 * This program prompts the user to enter an array of integers,
 * then finds and displays the maximum value and its index.
 *
 * Time Complexity: O(n) - single pass through the array
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get array size from user
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        // Step 2: Create the array
        int[] array = new int[size];

        // Step 3: Collect each element from the user
        System.out.println("Enter " + size + " integer(s), one per line:");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        // Step 4: Find the maximum value and its index
        int maxValue = array[0];
        int maxIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i];
                maxIndex = i;
            }
        }

        // Step 5: Display results
        System.out.println("\n--- Results ---");
        System.out.println("Maximum Value : " + maxValue);
        System.out.println("Found at Index: " + maxIndex);

        scanner.close();
    }
}
