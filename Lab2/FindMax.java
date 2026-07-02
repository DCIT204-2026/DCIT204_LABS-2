import java.util.Scanner;
 
/**
 * DCIT 204 - Lab 2, Task 1
 * FindMax.java
 *
 * Interactive program that reads an array of integers from the user
 * and determines the maximum value in the array along with the index
 * at which it occurs, using a simple linear search.
 */
public class FindMax {
 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        // Step 1: Get the number of elements in the array
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();
 
        // Basic validation to make sure the array size makes sense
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
 
        // Step 4: Linear search to find the maximum value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;
 
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }
 
        // Step 5: Display the results in a clear, professional format
        System.out.println("\n----------------------------------------");
        System.out.println("           FIND MAXIMUM RESULT           ");
        System.out.println("----------------------------------------");
        System.out.print("Array Elements: ");
        printArray(numbers);
        System.out.println("Maximum Value : " + maxValue);
        System.out.println("Found at Index: " + maxIndex);
        System.out.println("----------------------------------------");
 
        scanner.close();
    }
 
    /**
     * Utility method to print an array in a clean, readable format.
     */
    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}