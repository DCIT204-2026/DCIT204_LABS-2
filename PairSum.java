import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("    Task 2: Pair Sum (Brute Force)       ");
        System.out.println("=========================================");
        
        // 1. Get array size
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        
        if (size < 2) {
            System.out.println("Error: Pair searching requires at least 2 elements.");
            return;
        }
        
        // 2. Populate array
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element at index " + i + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        // 3. Get target sum
        System.out.print("Enter the Target Sum: ");
        int targetSum = scanner.nextInt();
        
        // 4. Algorithm: Nested loops for Brute Force pairs
        boolean pairFound = false;
        
        System.out.println("\n-----------------------------------------");
        System.out.println("Searching Results:");
        System.out.println("-----------------------------------------");
        
        // Outer loop picks the first element
        for (int i = 0; i < size - 1; i++) {
            // Inner loop picks the next element, avoiding self-pairing
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    System.out.println("Matching Pair Found!");
                    System.out.println("Indices : [" + i + "] and [" + j + "]");
                    System.out.println("Values  : " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + targetSum);
                    pairFound = true;
                    break; // Stop inner loop
                }
            }
            if (pairFound) break; // Stop outer loop once unique pair is found
        }
        
        if (!pairFound) {
            System.out.println("No pair exists in the array whose sum equals " + targetSum + ".");
        }
        System.out.println("=========================================");
        
        scanner.close();
    }
}