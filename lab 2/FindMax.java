import java.util.Scanner;

/**
 * FindMax - Interactive program to find the maximum value and its index in an array
 * DCIT 204 - Lab 2
 */
public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Display program header
        System.out.println("=" .repeat(50));
        System.out.println("    FIND MAXIMUM VALUE IN ARRAY");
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
        
        // Find maximum value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;
        
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }
        
        // Display results in professional format
        System.out.println("\n" + "=" .repeat(50));
        System.out.println("    RESULTS");
        System.out.println("=" .repeat(50));
        System.out.println("Array Elements: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println("\nMaximum Value: " + maxValue);
        System.out.println("Index of Maximum Value: " + maxIndex);
        System.out.println("=" .repeat(50));
        
        scanner.close();
    }
}