import java.util.Scanner;

/**
 * Task 2: Interactive Pair Sum (Brute Force)
 * This program prompts the user to enter the size and elements of an array,
 * and a target sum. It then uses a brute-force approach (nested loops) to find
 * a pair of elements that sum up to the target.
 * 
 * Time Complexity: O(n^2) - nested loops check all combinations of pairs.
 * Space Complexity: O(1) auxiliary space.
 */
public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("==================================================");
        System.out.println("       Interactive Pair Sum (Brute Force)         ");
        System.out.println("==================================================");
        
        // Step 1: Prompt the user for the array size (must be >= 2 for a pair)
        int size = 0;
        while (true) {
            System.out.print("Enter the number of elements in the array (must be >= 2): ");
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                if (size >= 2) {
                    break;
                } else {
                    System.out.println("Error: Size must be at least 2 to search for a pair.");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter a valid integer.");
                scanner.next(); // clear invalid token
            }
        }
        
        // Step 2: Accept each array element from the user
        int[] array = new int[size];
        System.out.println("\nEnter " + size + " integer elements:");
        for (int i = 0; i < size; i++) {
            while (true) {
                System.out.print("Element " + i + " (at index " + i + "): ");
                if (scanner.hasNextInt()) {
                    array[i] = scanner.nextInt();
                    break;
                } else {
                    System.out.println("Error: Invalid input. Please enter an integer.");
                    scanner.next(); // clear invalid token
                }
            }
        }
        
        // Step 3: Prompt the user to enter a Target Sum
        int targetSum = 0;
        while (true) {
            System.out.print("\nEnter the target sum to search for: ");
            if (scanner.hasNextInt()) {
                targetSum = scanner.nextInt();
                break;
            } else {
                System.out.println("Error: Invalid input. Please enter a valid integer.");
                scanner.next(); // clear invalid token
            }
        }
        
        // Step 4 & 5: Brute Force (Nested Loop) algorithm to search for a matching pair
        boolean found = false;
        int index1 = -1;
        int index2 = -1;
        
        // Outer loop runs from 0 to size - 2
        // Inner loop runs from outer loop + 1 to size - 1
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (array[i] + array[j] == targetSum) {
                    index1 = i;
                    index2 = j;
                    found = true;
                    break; // break the inner loop
                }
            }
            if (found) {
                break; // break the outer loop since we want to find a single pair
            }
        }
        
        // Step 6: Display results
        System.out.println("\n=================== Results ======================");
        if (found) {
            int val1 = array[index1];
            int val2 = array[index2];
            System.out.println("Status: Matching pair found!");
            System.out.println("Indices: Index " + index1 + " and Index " + index2);
            System.out.println("Values: " + val1 + " and " + val2);
            System.out.println("Equation: " + val1 + " + " + val2 + " = " + targetSum);
        } else {
            System.out.println("Status: No matching pair exists.");
            System.out.println("Message: Checked all unique combinations. No two numbers sum up to " + targetSum + ".");
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Complexity Analysis:");
        System.out.println("- Time Complexity: O(n^2) - Nested loop structure checks up to n * (n - 1) / 2 combinations.");
        System.out.println("- Space Complexity: O(1) - Constant auxiliary space used.");
        System.out.println("==================================================");
        
        scanner.close();
    }
}
