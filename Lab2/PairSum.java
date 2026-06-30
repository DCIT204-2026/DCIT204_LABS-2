package Lab2;

import java.util.Scanner;
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        while (size <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            size = scanner.nextInt();
        }

        // Step 2: Create the array
        int[] numbers = new int[size];

        // Step 3: Collect each element from the user
        System.out.println("Enter " + size + " integer value(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 4: Get the target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 5: Brute force (nested loop) search for a matching pair
        boolean found = false;
        int firstIndex = -1;
        int secondIndex = -1;

        for (int i = 0; i < numbers.length && !found; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break;
                }
            }
        }

        // Step 6: Display the results
        System.out.println("\n--- Pair Sum: Results ---");
        if (found) {
            System.out.println("Pair found!");
            System.out.println("Indices: [" + firstIndex + ", " + secondIndex + "]");
            System.out.println("Values: " + numbers[firstIndex] + " and " + numbers[secondIndex]);
            System.out.println("Equation: " + numbers[firstIndex] + " + " + numbers[secondIndex]
                    + " = " + target);
        } else {
            System.out.println("No pair found whose sum equals " + target + ".");
        }
        System.out.println("--------------------------");

        scanner.close();
    }
}