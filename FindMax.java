import java.util.Scanner;

/**
 * FindMax.java
 *
 * Interactive program that finds the largest value in an array
 * and the index at which it occurs.
 *
 * Algorithm: Linear Search
 * Time Complexity: O(n) - we visit every element exactly once.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("      INTERACTIVE FIND MAXIMUM PROGRAM");
        System.out.println("=========================================");

        // Step 1: Get the number of elements
        int size = readPositiveInt(scanner, "Enter the number of elements in the array: ");

        // Step 2: Create the array
        int[] numbers = new int[size];

        // Step 3: Collect array elements from the user
        System.out.println("\nEnter " + size + " integer value(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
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

        // Step 5: Display results in a clear, professional format
        System.out.println("\n=========================================");
        System.out.println("                RESULTS");
        System.out.println("=========================================");
        System.out.print("Array Entered      : [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i != numbers.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        System.out.println("Maximum Value       : " + maxValue);
        System.out.println("Index of Maximum    : " + maxIndex);
        System.out.println("=========================================");

        scanner.close();
    }

    /**
     * Reads a positive integer from the user, re-prompting until valid input
     * is given. This keeps the main logic clean and guards against bad
     * input (e.g. zero, negative numbers, or non-integers).
     */
    private static int readPositiveInt(Scanner scanner, String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value > 0) {
                    return value;
                } else {
                    System.out.println("Please enter a number greater than 0.");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next(); // discard invalid token
            }
        }
    }
}
