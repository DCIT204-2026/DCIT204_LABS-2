import java.util.Scanner;

/**
 * FindMax.java
 * 
 * This program finds the maximum value in a user-defined integer array
 * and displays the value along with its index position.
 * 
 * Algorithm: Linear Search for Maximum
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class FindMax {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        // ─────────────────────────────────────────────────────────────
        // STEP 1: Get array size from user
        // ─────────────────────────────────────────────────────────────
        System.out.println("══════════════════════════════════════════");
        System.out.println("        FIND MAXIMUM VALUE TOOL          ");
        System.out.println("══════════════════════════════════════════");
        System.out.println();
        
        int size = 0;
        
        // Input validation: ensure size is a positive integer
        while (true) {
            System.out.print("Enter the number of elements in the array: ");
            
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                
                if (size > 0) {
                    break; // Valid input received
                } else {
                    System.out.println("  [ERROR] Array size must be greater than 0. Try again.");
                }
            } else {
                System.out.println("  [ERROR] Invalid input. Please enter a whole number.");
                scanner.next(); // Discard invalid token
            }
        }
        
        // ─────────────────────────────────────────────────────────────
        // STEP 2: Create array and populate with user input
        // ─────────────────────────────────────────────────────────────
        int[] array = new int[size];
        
        System.out.println();
        System.out.println("Enter " + size + " integer value(s):");
        System.out.println("─────────────────────────────────────────");
        
        for (int i = 0; i < size; i++) {
            
            while (true) {
                System.out.print("  Element [" + i + "]: ");
                
                if (scanner.hasNextInt()) {
                    array[i] = scanner.nextInt();
                    break; // Valid integer entered
                } else {
                    System.out.println("  [ERROR] Invalid input. Please enter a whole number.");
                    scanner.next(); // Discard invalid token
                }
            }
        }
        
        // ─────────────────────────────────────────────────────────────
        // STEP 3: Find the maximum value and its index
        // ─────────────────────────────────────────────────────────────
        
        /*
         * Algorithm Explanation:
         * - Assume the first element is the maximum
         * - Iterate through remaining elements
         * - If a larger element is found, update maxValue and maxIndex
         * - After full traversal, maxValue holds the largest element
         */
        
        int maxValue = array[0];   // Assume first element is maximum
        int maxIndex = 0;          // Track index of maximum element
        
        for (int i = 1; i < array.length; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i]; // Update maximum
                maxIndex = i;        // Update index of maximum
            }
        }
        
        // ─────────────────────────────────────────────────────────────
        // STEP 4: Display results
        // ─────────────────────────────────────────────────────────────
        System.out.println();
        System.out.println("═════════════════════════════════════════");
        System.out.println("                 RESULTS                 ");
        System.out.println("══════════════════════════════════════════");
        
        // Display the array contents
        System.out.print("║  Array: [ ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
        
        System.out.println("══════════════════════════════════════════");
        System.out.printf("║  Maximum Value : %-24d║%n", maxValue);
        System.out.printf("║  Found at Index: %-24d║%n", maxIndex);
        System.out.println("══════════════════════════════════════════");
        System.out.println();
        System.out.println("  >> The largest value is " + maxValue 
                         + " at index " + maxIndex + ".");
        
        scanner.close();
    }
}
