import java.util.Scanner;

/**
 * PairSum.java
 * 
 * This program searches for a unique pair of numbers in a user-defined
 * integer array whose sum equals a specified target value.
 * 
 * Algorithm: Brute Force (Nested Loop)
 * Time Complexity: O(n²)
 * Space Complexity: O(n)
 */
public class PairSum {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        // ─────────────────────────────────────────────────────────────
        // STEP 1: Display header and get array size
        // ─────────────────────────────────────────────────────────────
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║       PAIR SUM FINDER (BRUTE FORCE)      ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();
        
        int size = 0;
        
        // Input validation: size must be at least 2 (need a pair)
        while (true) {
            System.out.print("Enter the number of elements in the array: ");
            
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                
                if (size >= 2) {
                    break; // Valid input received
                } else {
                    System.out.println("  [ERROR] Array must have at least 2 elements to form a pair.");
                }
            } else {
                System.out.println("  [ERROR] Invalid input. Please enter a whole number.");
                scanner.next(); // Discard invalid token
            }
        }
        
        // ─────────────────────────────────────────────────────────────
        // STEP 2: Populate array with user input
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
        // STEP 3: Get target sum from user
        // ─────────────────────────────────────────────────────────────
        int target = 0;
        
        System.out.println();
        
        while (true) {
            System.out.print("Enter the Target Sum to search for: ");
            
            if (scanner.hasNextInt()) {
                target = scanner.nextInt();
                break; // Valid input received
            } else {
                System.out.println("  [ERROR] Invalid input. Please enter a whole number.");
                scanner.next(); // Discard invalid token
            }
        }
        
        // ─────────────────────────────────────────────────────────────
        // STEP 4: Brute Force Search - Nested Loop Algorithm
        // ─────────────────────────────────────────────────────────────
        
        /*
         * Algorithm Explanation:
         * - Use two nested loops to check every possible pair (i, j)
         * - Outer loop: i goes from index 0 to n-2
         * - Inner loop: j goes from i+1 to n-1  (avoids duplicate pairs)
         * - If array[i] + array[j] == target, a pair is found
         * - Stop at the FIRST matching pair found
         * 
         * Example: array = [2, 7, 4, 1], target = 9
         *   i=0, j=1 → 2 + 7 = 9 ✓ FOUND!
         */
        
        boolean pairFound = false;  // Flag to track if a pair was found
        int foundIndex1 = -1;       // Index of first element in pair
        int foundIndex2 = -1;       // Index of second element in pair
        
        // Outer loop: first element of the pair
        outerLoop:
        for (int i = 0; i < array.length - 1; i++) {
            
            // Inner loop: second element of the pair (starts after i)
            for (int j = i + 1; j < array.length; j++) {
                
                // Check if current pair sums to target
                if (array[i] + array[j] == target) {
                    pairFound   = true;
                    foundIndex1 = i;
                    foundIndex2 = j;
                    break outerLoop; // Exit both loops immediately
                }
            }
        }
        
        // ─────────────────────────────────────────────────────────────
        // STEP 5: Display results
        // ─────────────────────────────────────────────────────────────
        System.out.println();
        System.out.println("══════════════════════════════════════════");
        System.out.println("                  RESULTS                 ");
        System.out.println("══════════════════════════════════════════");
        
        // Display the array contents
        System.out.print("║  Array : [ ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
        
        System.out.printf("║  Target: %-32d║%n", target);
        System.out.println("╠══════════════════════════════════════════╣");
        
        if (pairFound) {
            // ── Pair was found ──────────────────────────────────────
            int val1 = array[foundIndex1];
            int val2 = array[foundIndex2];
            
            System.out.println("║  STATUS : ✔  Pair Found!                 ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.printf("║  Index 1 : %-30d║%n", foundIndex1);
            System.out.printf("║  Index 2 : %-30d║%n", foundIndex2);
            System.out.printf("║  Value 1 : %-30d║%n", val1);
            System.out.printf("║  Value 2 : %-30d║%n", val2);
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.printf("║  Equation: %d + %d = %d%n", val1, val2, target);
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.println();
            System.out.println("  >> Pair found at indices [" + foundIndex1 
                             + "] and [" + foundIndex2 + "]: "
                             + val1 + " + " + val2 + " = " + target);
        } else {
            // ── No pair was found ───────────────────────────────────
            System.out.println("║  STATUS : ✘  No Pair Found               ║");
            System.out.println("╚══════════════════════════════════════════");
            System.out.println();
            System.out.println("  >> No two elements in the array sum to " 
                             + target + ".");
        }
        
        scanner.close();
    }
}
