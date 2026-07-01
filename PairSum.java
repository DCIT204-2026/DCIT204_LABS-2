import java.util.Scanner;
import java.util.Arrays;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the size of the array: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Error: Invalid input. Please enter a valid integer for the array size.");
            scanner.close();
            return;
        }
        int size = scanner.nextInt();
        
        if (size < 2) {
            System.out.println("Error: Array size must be at least 2 to search for a pair of numbers.");
            scanner.close();
            return;
        }
        
        int[] numbers = new int[size];
        System.out.println("Please enter " + size + " integer elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element at index " + i + ": ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                System.out.print("Enter element at index " + i + ": ");
                scanner.next(); // discard non-integer input
            }
            numbers[i] = scanner.nextInt();
        }
        
        System.out.print("Enter the Target Sum: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid integer for the target sum.");
            System.out.print("Enter the Target Sum: ");
            scanner.next(); // discard non-integer input
        }
        int targetSum = scanner.nextInt();
        
        // Brute Force (Nested Loop) Search
        boolean pairFound = false;
        int index1 = -1;
        int index2 = -1;
        
        // Loop through all unique pairs
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    index1 = i;
                    index2 = j;
                    pairFound = true;
                    break;
                }
            }
            if (pairFound) {
                break;
            }
        }
        
        // Display Results
        System.out.println("\n==================================");
        System.out.println("         PAIR SUM RESULTS         ");
        System.out.println("==================================");
        System.out.println("Array entered: " + Arrays.toString(numbers));
        System.out.println("Target Sum: " + targetSum);
        
        if (pairFound) {
            System.out.println("Status: Matching Pair Found!");
            System.out.println("Indices: " + index1 + " and " + index2);
            System.out.println("Values: " + numbers[index1] + " and " + numbers[index2]);
            System.out.println("Equation: " + numbers[index1] + " + " + numbers[index2] + " = " + targetSum);
        } else {
            System.out.println("Status: No matching pair exists whose sum equals the target sum.");
        }
        System.out.println("==================================");
        
        scanner.close();
    }
}
