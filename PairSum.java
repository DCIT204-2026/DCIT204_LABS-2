import java.util.Scanner;
public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the array size from the user
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // Create the array based on that size
        int[] numbers = new int[size];

        // Step 2: Fill the array with user inputs
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3: Get the target sum
        System.out.print("Enter the Target Sum to search for: ");
        int targetSum = scanner.nextInt();

        // Variable to keep track of whether we found a match
        boolean found = false;

        // Step 4: The Brute Force Nested Loop Algorithm
        System.out.println("\n--- Searching for Pairs ---");

        // The outer loop picks the first number
        for (int i = 0; i < numbers.length; i++) {

            // The inner loop picks the second number, starting right after the first one (i + 1)
            for (int j = i + 1; j < numbers.length; j++) {

                // Check if their sum matches the target
                if (numbers[i] + numbers[j] == targetSum) {
                    System.out.println("Unique Pair Found!");
                    System.out.println("Index 1: " + i + " (Value: " + numbers[i] + ")");
                    System.out.println("Index 2: " + j + " (Value: " + numbers[j] + ")");
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + targetSum);

                    found = true;
                    break; // Stops the inner loop
                }
            }
            if (found) {
                break; // Stops the outer loop if a pair was found
            }
        }

        // Step 5: If the loops finished and nothing was found
        if (!found) {
            System.out.println("No unique pair exists whose sum equals " + targetSum + ".");
        }

        scanner.close();
    }
}
