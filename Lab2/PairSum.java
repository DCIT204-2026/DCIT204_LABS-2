import java.util.Scanner;

/**
 * DCIT 204 - Lab 2 | Task 2: Interactive Pair Sum (Brute Force)
 *
 * This program searches a user-supplied array for any pair of elements
 * at distinct indices whose sum equals a user-specified target value.
 *
 * Algorithm : Brute-Force Nested Loop
 * Time Complexity: O(n²) — every unique pair is checked once.
 *
 * @author Caleb (22392653)
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        System.out.println("          PAIR SUM FINDER PROGRAM          ");
       

        // ── Step 1: Read array size ───────────────────────────────────
        int size = 0;
        while (size < 2) {
            System.out.print("Enter the number of elements: ");
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                if (size < 2) {
                    System.out.println("  [!] Array must have at least 2 elements to form a pair.");
                }
            } else {
                System.out.println("  [!] Invalid input. Please enter a whole number.");
                scanner.next();
            }
        }

        // ── Step 2: Create and populate array ─────────────────────────
        int[] array = new int[size];

        System.out.println("\nEnter " + size + " integer(s) one at a time:");
        for (int i = 0; i < size; i++) {
            boolean valid = false;
            while (!valid) {
                System.out.print("  Element [" + i + "]: ");
                if (scanner.hasNextInt()) {
                    array[i] = scanner.nextInt();
                    valid = true;
                } else {
                    System.out.println("  [!] Invalid input. Please enter a whole number.");
                    scanner.next();
                }
            }
        }

        // ── Step 3: Read target sum ───────────────────────────────────
        System.out.print("\nEnter the Target Sum: ");
        while (!scanner.hasNextInt()) {
            System.out.println("  [!] Invalid input. Please enter a whole number.");
            scanner.next();
            System.out.print("Enter the Target Sum: ");
        }
        int targetSum = scanner.nextInt();

        // ── Step 4 & 5: Brute-force nested loop search ────────────────
        boolean pairFound = false;

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == targetSum) {

                    // Print header once before the first match
                    if (!pairFound) {
                        
                        System.out.println("                  RESULTS                  ");
                       
                        System.out.print("Array      : [ ");
                        for (int k = 0; k < array.length; k++) {
                            System.out.print(array[k]);
                            if (k < array.length - 1) System.out.print(", ");
                        }
                        System.out.println(" ]");
                        System.out.println("Target Sum : " + targetSum);
                        System.out.println("--------------------------------------------");
                        System.out.println("  Pair(s) Found:");
                        pairFound = true;
                    }

                    // Display indices, values, and the equation
                    System.out.println("    Index [" + i + "] and Index [" + j + "]"
                            + "  =>  " + array[i] + " + " + array[j] + " = " + targetSum);
                }
            }
        }

        // ── Step 6: No pair found ─────────────────────────────────────
        if (!pairFound) {
           
            System.out.println("                  RESULTS                  ");

            System.out.print("Array      : [ ");
            for (int k = 0; k < array.length; k++) {
                System.out.print(array[k]);
                if (k < array.length - 1) System.out.print(", ");
            }
            System.out.println(" ]");
            System.out.println("Target Sum : " + targetSum);
            System.out.println("--------------------------------------------");
            System.out.println("  No pair found that adds up to " + targetSum + ".");
        }


        scanner.close();
    }
}
