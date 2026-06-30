/**
 * DCIT 204 - Lab 2: Find Maximum Algorithm
 * Author: Issaka Sa-ad Timbilla
 * Student ID: 22410530
 *
 * Finds the largest value in a user-supplied array
 * and reports its index. Time complexity: O(n).
 */
import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask how many numbers the user wants to enter
        System.out.print("Enter the number of elements in the array: ");
        int n = input.nextInt();

        // Create an array of that exact size
        int[] numbers = new int[n];

        // Fill the array, one number at a time
        System.out.println("Enter " + n + " integers, one per line:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = input.nextInt();
        }

        // Pretend the first element is the biggest. Track its index too.
        int maxValue = numbers[0];
        int maxIndex = 0;

        // Walk through the rest, updating the champion when we find a bigger value
        for (int i = 1; i < n; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // Show the result clearly
        System.out.println("\n========== RESULT ==========");
        System.out.println("Maximum value : " + maxValue);
        System.out.println("Found at index: " + maxIndex);
        System.out.println("============================");

        input.close();
    }
}