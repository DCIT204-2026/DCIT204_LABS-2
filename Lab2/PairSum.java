import java.util.Scanner;
 
/**
 * DCIT 204 - Lab 2, Task 2
 * PairSum.java
 *
 * Interactive program that reads an array of integers and a target sum
 * from the user, then uses the Brute Force (Nested Loop) algorithm to
 * search for a unique pair of numbers whose sum equals the target.
 *
 * Time Complexity: O(n^2) — every element is compared against every
 * other element that comes after it.
 */
public class PairSum {
 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        // Step 1: Get the number of elements in the array
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();
 
        while (size <= 0) {
            System.out.print("Array size must be a positive integer. Please try again: ");
            size = scanner.nextInt();
        }
 
        // Step 2: Create the array
        int[] numbers = new int[size];
 
        // Step 3: Collect each array element from the user
        System.out.println("Enter " + size + " integer value(s), one at a time:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }
 
        // Step 4: Get the target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();
 
        // Step 5: Brute Force (Nested Loop) search for a matching pair
        boolean pairFound = false;
        int firstIndex = -1;
        int secondIndex = -1;
 
        for (int i = 0; i < numbers.length && !pairFound; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    pairFound = true;
                    break;
                }
            }
        }
 
        // Step 6: Display results
        System.out.println("\n----------------------------------------");
        System.out.println("             PAIR SUM RESULT              ");
        System.out.println("----------------------------------------");
 
        if (pairFound) {
            int a = numbers[firstIndex];
            int b = numbers[secondIndex];
            System.out.println("Pair Found!");
            System.out.println("Index 1        : " + firstIndex + "  (Value: " + a + ")");
            System.out.println("Index 2        : " + secondIndex + "  (Value: " + b + ")");
            System.out.println("Equation       : " + a + " + " + b + " = " + target);
        } else {
            System.out.println("No pair of numbers in the array sums to " + target + ".");
        }
 
        System.out.println("----------------------------------------");
 
        scanner.close();
    }
}