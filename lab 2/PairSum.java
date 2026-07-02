import java.util.Scanner;

/**
 * PairSum - Interactive program to find pairs that sum to a target value
 * DCIT 204 - Lab 2
 */
public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Display program header
        System.out.println("=" .repeat(50));
        System.out.println("    PAIR SUM BRUTE FORCE SEARCH");
        System.out.println("=" .repeat(50));
        
        // Prompt user for array size
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();
        
        // Validate input
        while (size <= 0) {
            System.out.println("Error: Array size must be positive.");
            System.out.print("Enter the number of elements in the array: ");
            size = scanner.nextInt();
        }
        
        // Create array
        int[] numbers = new int[size];
        
        // Accept array elements from user
        System.out.println("\nEnter " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }
        
        // Prompt user for target sum
        System.out.print("\nEnter the Target Sum: ");
        int target = scanner.nextInt();
        
        // Display array for reference
        System.out.println("\nArray Elements: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\nTarget Sum: " + target);
        
        // Brute Force Search for pair
        boolean found = false;
        int pairCount = 0;
        
        System.out.println("\n" + "=" .repeat(50));
        System.out.println("    SEARCH RESULTS");
        System.out.println("=" .repeat(50));
        
        // Nested loops for brute force pair search
        for (int i = 0; i < numbers.length - 1 && !found; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("✓ PAIR FOUND!");
                    System.out.println("  Index " + i + " + Index " + j);
                    System.out.println("  " + numbers[i] + " + " + numbers[j] + " = " + target);
                    found = true;
                    pairCount++;
                    break; // Exit inner loop after finding first unique pair
                }
            }
        }
        
        // Display appropriate message if no pair found
        if (!found) {
            System.out.println("✗ No pair found that sums to " + target);
            System.out.println("  All possible pairs were checked.");
        } else {
            System.out.println("\nSearch completed. Found " + pairCount + " unique pair(s).");
        }
        
        System.out.println("=" .repeat(50));
        
        // Display time complexity information
        System.out.println("\nTime Complexity: O(n²) - Brute Force Algorithm");
        System.out.println("Number of comparisons: " + (size * (size - 1) / 2) + " (n(n-1)/2)");
        
        scanner.close();
    }
}