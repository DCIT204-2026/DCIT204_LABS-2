import java.util.Scanner;

public class InteractivePairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompt the user for the array size
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        // 2. Accept each array element from the user
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // 3. Prompt the user to enter a Target Sum
        System.out.print("Enter the Target Sum: ");
        int targetSum = scanner.nextInt();

        // 4. Use Brute Force (Nested Loop) to search for a matching pair
        boolean pairFound = false;

        // Outer loop picks the first element
        for (int i = 0; i < size; i++) {
            // Inner loop looks for a matching element ahead of it
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    // 5. If a pair is found, display the details
                    System.out.println("\n--- Pair Found! ---");
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Values: " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + targetSum);
                    
                    pairFound = true;
                    break; // Remove this break if you want to find ALL unique pairs instead of just the first one
                }
            }
            if (pairFound) break; 
        }

        // 6. If no pair exists, print an appropriate message
        if (!pairFound) {
            System.out.println("\nNo unique pair of numbers sums up to the target value of " + targetSum + ".");
        }

        scanner.close();
    }
}