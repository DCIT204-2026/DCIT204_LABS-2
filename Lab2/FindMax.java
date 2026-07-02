import java.util.Scanner;

/**
 * FindMax.java
 *
 * Interactive console program that finds the maximum value in an
 * array and the index at which it occurs, using a simple linear
 * search (Find Maximum) algorithm.
 *
 * Time Complexity: O(n) - the array is scanned exactly once.
 * Space Complexity: O(n) - for storing the input array.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the number of elements from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = readPositiveInt(scanner);

        // Step 2: Create the array
        int[] numbers = new int[size];

        // Step 3: Collect array elements from the user
        System.out.println("Enter " + size + " integer value(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 4: Find the maximum value and its index (linear search)
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // Step 5: Display the results
        System.out.println("\n================ RESULTS ================");
        System.out.println("Array Entered   : " + arrayToString(numbers));
        System.out.println("Maximum Value   : " + maxValue);
        System.out.println("Found at Index  : " + maxIndex);
        System.out.println("===========================================");

        scanner.close();
    }

    /**
     * Reads an integer from the scanner and re-prompts until the
     * value entered is strictly positive (array size must be > 0).
     */
    private static int readPositiveInt(Scanner scanner) {
        int value;
        while (true) {
            value = scanner.nextInt();
            if (value > 0) {
                break;
            }
            System.out.print("Please enter a positive integer greater than 0: ");
        }
        return value;
    }

    /**
     * Builds a readable, comma-separated string representation
     * of an integer array, e.g. "[3, 7, 1, 9]".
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
