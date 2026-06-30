/**
 * DCIT 204 - Lab 2: Pair Sum (Brute Force)
 * Author: Issaka Sa-ad Timbilla
 * Student ID: 22410530
 *
 * Finds a pair of array elements whose sum equals
 * a target value using nested-loop brute force.
 * Time complexity: O(n^2).
 */
import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask for array size
        System.out.print("Enter the number of elements in the array: ");
        int n = input.nextInt();

        // Create the array
        int[] numbers = new int[n];

        // Read each element from the user
        System.out.println("Enter " + n + " integers, one per line:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = input.nextInt();
        }

        // Ask for the target sum
        System.out.print("Enter the target sum: ");
        int target = input.nextInt();

        // Brute force search using nested loops
        boolean found = false;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\n========== PAIR FOUND ==========");
                    System.out.println("Indices : [" + i + ", " + j + "]");
                    System.out.println("Values  : " + numbers[i] + ", " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    System.out.println("================================");
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        if (!found) {
            System.out.println("\nNo pair in the array adds up to " + target + ".");
        }

        input.close();
    }
}