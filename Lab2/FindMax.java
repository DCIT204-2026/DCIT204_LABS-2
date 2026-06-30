package Lab2;

import java.util.Scanner;


public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Basic validation so the program doesn't crash on bad input
        while (size <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            size = scanner.nextInt();
        }

        int[] array = new int[size];

        // Step 2: Collect array elements from the user
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        // Step 3: Linear search for the maximum value and its index
        int maxValue = array[0];
        int maxIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i];
                maxIndex = i;
            }
        }

        // Step 4: Display the results
        System.out.println("\n--- Find Maximum Results ---");
        System.out.println("Maximum value: " + maxValue);
        System.out.println("Found at index: " + maxIndex);
        System.out.println("-----------------------------");

        scanner.close();
    }
    
}