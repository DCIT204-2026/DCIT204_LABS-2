import java.util.Scanner;


public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("       Pair Sum Brute Force Program     ");


        // Step 1: Get array size from user
        System.out.print("\nEnter the number of elements: ");
        int size = scanner.nextInt();

        // Validate that the size is at least 2 (need at least a pair)
        if (size < 2) {
            System.out.println("Error: Array must have at least 2 elements to find a pair.");
            scanner.close();
            return;
        }

        // Step 2: Create and populate the array
        int[] array = new int[size];

        System.out.println("\nEnter " + size + " integer(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        // Step 3: Get the target sum from the user
        System.out.print("\nEnter the Target Sum: ");
        int targetSum = scanner.nextInt();

        // Step 4: Brute-force search using a nested loop
        // Compare every unique pair (i, j) where i < j to avoid duplicate pairs
        boolean pairFound = false;

        System.out.println("Results");

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == targetSum) {
                    // Step 5: Display the pair if found
                    System.out.println("  Pair Found!");
                    System.out.println("  Index [" + i + "] = " + array[i]);
                    System.out.println("  Index [" + j + "] = " + array[j]);
                    System.out.println("  Equation: " + array[i] + " + " + array[j] + " = " + targetSum);
                    pairFound = true;
                    break;  // Stop after finding the first valid pair
                }
            }
            if (pairFound) break;  // Exit outer loop once pair is found
        }

        // Step 6: Inform the user if no pair was found
        if (!pairFound) {
            System.out.println("  No pair found that adds up to " + targetSum + ".");
        }


        scanner.close();
    }
}