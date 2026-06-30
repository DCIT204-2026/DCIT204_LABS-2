package Lab2;

import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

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

        // Step 3: Get the target sum
        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        // Step 4: Brute force nested loop search for a matching pair
        boolean found = false;

        for (int i = 0; i < array.length && !found; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    System.out.println("\n--- Pair Sum Results ---");
                    System.out.println("Pair found at indices " + i + " and " + j + ".");
                    System.out.println("Values: " + array[i] + " and " + array[j]);
                    System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + target);
                    System.out.println("------------------------");
                    found = true;
                    break;
                }
            }
        }

        // Step 5: Handle the case where no pair is found
        if (!found) {
            System.out.println("\n--- Pair Sum Results ---");
            System.out.println("No pair of elements in the array sums to " + target + ".");
            System.out.println("------------------------");
        }

        scanner.close();
    }
}