import java.util.Scanner;

/**
 * Task 1: Interactive Find Maximum Algorithm
 *
 * Prompts the user for an array of integers, then searches through the
 * array to find the largest value and the index at which it occurs.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Prompt for the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int size = readPositiveInt(scanner);

        // Step 2: Create the array
        int[] numbers = new int[size];

        // Step 3: Prompt for each element
        System.out.println("Enter " + size + " integer value(s):");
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

        // Step 5: Display results
        printResults(numbers, maxValue, maxIndex);

        scanner.close();
    }

    private static int readPositiveInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a whole number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        while (value <= 0) {
            System.out.print("Array size must be greater than zero. Try again: ");
            while (!scanner.hasNextInt()) {
                scanner.next();
            }
            value = scanner.nextInt();
        }
        return value;
    }

    private static void printResults(int[] numbers, int maxValue, int maxIndex) {
        System.out.println();
        System.out.println("========================================");
        System.out.println("            FIND MAXIMUM RESULTS         ");
        System.out.println("========================================");

        System.out.print("Array Elements : [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.println("----------------------------------------");
        System.out.println("Maximum Value  : " + maxValue);
        System.out.println("Found at Index : " + maxIndex);
        System.out.println("========================================");
    }
}