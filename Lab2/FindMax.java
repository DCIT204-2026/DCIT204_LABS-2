import java.util.Scanner;

/**
 * DCIT 204 - Lab 2 | Task 1: Interactive Find Maximum Algorithm
 *
 * This program finds the largest value in a user-supplied array
 * and reports its value and index position.
 *
 * Time Complexity: O(n) — single linear pass through the array.
 *
 * @author Caleb (22392653)
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.println("        FIND MAXIMUM VALUE PROGRAM         ");
       

        // ── Step 1: Read array size ───────────────────────────────────
        int size = 0;
        while (size <= 0) {
            System.out.print("Enter the number of elements: ");
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                if (size <= 0) {
                    System.out.println("  [!] Size must be a positive integer. Try again.");
                }
            } else {
                System.out.println("  [!] Invalid input. Please enter a whole number.");
                scanner.next(); // discard bad token
            }
        }

        // ── Step 2: Create array ──────────────────────────────────────
        int[] array = new int[size];

        // ── Step 3: Populate array from user input ────────────────────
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

        // ── Step 4: Linear scan to find max value and its index ───────
        int maxValue = array[0];
        int maxIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i];
                maxIndex = i;
            }
        }

        // ── Step 5: Display results ───────────────────────────────────
        
        System.out.println("                  RESULTS                  ");
       

        System.out.print("Array        : [ ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.println(" ]");

        
        System.out.println("  Maximum Value : " + maxValue);
        System.out.println("  Found at Index: " + maxIndex);
        

        scanner.close();
    }
}
