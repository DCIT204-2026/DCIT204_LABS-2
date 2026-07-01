import java.util.Scanner;

/**
 * PairSum.java
 *
 * Interactive program that searches an array for a unique pair of
 * numbers whose sum equals a user-specified target value.
 *
 * Algorithm: Brute Force (Nested Loop)
 * Time Complexity: O(n^2) - for every element, we compare against
 * every other element that comes after it.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("     INTERACTIVE PAIR SUM PROGRAM");
        System.out.println("        (Brute Force Search)");
        System.out.println("=========================================");

        // Step 1: Get the number of elements
        int size = readPositiveInt(scanner, "Enter the number of elements in the array: ");

        // Step 2 & 3: Create array and collect elements
        int[] numbers = new int[size];
        System.out.println("\nEnter " + size + " integer value(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3 (target): Get the target sum
        System.out.print("\nEnter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 4: Brute force nested loop search
        boolean found = false;
        int firstIndex = -1;
        int secondIndex = -1;

        for (int i = 0; i < numbers.length && !found; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break;
                }
            }
        }

        // Step 5 & 6: Display results
        System.out.println("\n=========================================");
        System.out.println("                RESULTS");
        System.out.println("=========================================");

        if (found) {
            System.out.println("Pair Found!");
            System.out.println("Index 1        : " + firstIndex + "  (Value: " + numbers[firstIndex] + ")");
            System.out.println("Index 2        : " + secondIndex + "  (Value: " + numbers[secondIndex] + ")");
            System.out.println("Equation       : " + numbers[firstIndex] + " + " + numbers[secondIndex]
                    + " = " + target);
        } else {
            System.out.println("No pair of elements sums up to " + target + ".");
        }
        System.out.println("=========================================");

        scanner.close();
    }

    /**
     * Reads a positive integer from the user, re-prompting until valid input
     * is given.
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
