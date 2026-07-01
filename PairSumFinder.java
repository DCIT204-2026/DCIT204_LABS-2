import java.util.Scanner;

public class PairSumFinder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Prompt for array size
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        while (size <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            size = scanner.nextInt();
        }

        // Step 2: Create and fill the array
        int[] numbers = new int[size];
        System.out.println("\nEnter " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3: Prompt for target sum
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

        // Step 5 / 6: Display results
        System.out.println("\n===== Pair Sum Search Result =====");
        if (found) {
            int firstValue = numbers[firstIndex];
            int secondValue = numbers[secondIndex];

            System.out.println("A matching pair was found!");
            System.out.println("Index 1        : " + firstIndex);
            System.out.println("Index 2        : " + secondIndex);
            System.out.println("Value 1        : " + firstValue);
            System.out.println("Value 2        : " + secondValue);
            System.out.println("Equation       : " + firstValue + " + " + secondValue + " = " + target);
        } else {
            System.out.println("No pair of numbers in the array sums to " + target + ".");
        }
        System.out.println("===================================");

        scanner.close();
    }
}
