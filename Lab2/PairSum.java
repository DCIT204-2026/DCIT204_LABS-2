import java.util.Scanner;

/**
 * PairSum.java
 *
 * Interactive console program that searches an array for a unique
 * pair of numbers whose sum equals a user-provided target value,
 * using the Brute Force (Nested Loop) algorithm.
 *
 * Time Complexity: O(n^2) - every pair (i, j) with i < j is checked.
 * Space Complexity: O(n) - for storing the input array.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the number of elements from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = readPositiveInt(scanner);

        // Step 2: Create the array and collect elements
        int[] numbers = new int[size];
        System.out.println("Enter " + size + " integer value(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3: Get the target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 4: Brute Force (Nested Loop) pair search
        boolean found = false;
        int firstIndex = -1;
        int secondIndex = -1;

        outerLoop:
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break outerLoop;
                }
            }
        }

        // Step 5: Display the results
        System.out.println("\n================ RESULTS ================");
        System.out.println("Array Entered : " + arrayToString(numbers));
        System.out.println("Target Sum    : " + target);

        if (found) {
            int a = numbers[firstIndex];
            int b = numbers[secondIndex];
            System.out.println("Pair Found!");
            System.out.println("  Index 1 : " + firstIndex + " -> Value: " + a);
            System.out.println("  Index 2 : " + secondIndex + " -> Value: " + b);
            System.out.println("  Equation: " + a + " + " + b + " = " + target);
        } else {
            System.out.println("No pair was found whose sum equals " + target + ".");
        }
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
