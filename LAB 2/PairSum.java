import java.util.Scanner;

/**
 * Task 2: Interactive Pair Sum (Brute Force)
 *
 * Prompts the user for an array of integers and a target sum, then uses
 * a brute-force nested-loop search to find a unique pair of elements
 * whose values add up to the target sum.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Prompt for array size
        System.out.print("Enter the number of elements in the array: ");
        int size = readPositiveInt(scanner);

        // Step 2: Accept array elements
        int[] numbers = new int[size];
        System.out.println("Enter " + size + " integer value(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3: Prompt for the target sum
        System.out.print("Enter the Target Sum: ");
        int target = readInt(scanner);

        // Step 4: Brute-force nested loop search
        int firstIndex = -1;
        int secondIndex = -1;
        boolean found = false;

        outerLoop:
        for (int i = 0; i < numbers.length && !found; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break outerLoop;
                }
            }
        }

        // Step 5 / 6: Display results
        printResults(numbers, target, found, firstIndex, secondIndex);

        scanner.close();
    }

    /**
     * Reads any valid integer from the scanner, re-prompting on invalid input.
     */
    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a whole number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    /**
     * Reads a positive integer from the scanner, re-prompting if the
     * input is invalid or not greater than zero.
     */
    private static int readPositiveInt(Scanner scanner) {
        int value = readInt(scanner);
        while (value <= 0) {
            System.out.print("Array size must be greater than zero. Try again: ");
            value = readInt(scanner);
        }
        return value;
    }

    /**
     * Prints the array, target sum, and the outcome of the pair search
     * in a clean, professional format.
     */
    private static void printResults(int[] numbers, int target, boolean found,
                                      int firstIndex, int secondIndex) {
        System.out.println();
        System.out.println("========================================");
        System.out.println("             PAIR SUM RESULTS            ");
        System.out.println("========================================");

        System.out.print("Array Elements : [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.println("Target Sum     : " + target);
        System.out.println("----------------------------------------");

        if (found) {
            int firstValue = numbers[firstIndex];
            int secondValue = numbers[secondIndex];
            System.out.println("Pair Found!");
            System.out.println("Index 1        : " + firstIndex + "  (Value: " + firstValue + ")");
            System.out.println("Index 2        : " + secondIndex + "  (Value: " + secondValue + ")");
            System.out.println("Equation       : " + firstValue + " + " + secondValue + " = " + target);
        } else {
            System.out.println("No pair of elements sums to the target value " + target + ".");
        }

        System.out.println("========================================");
    }
}