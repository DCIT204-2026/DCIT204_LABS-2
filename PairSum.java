import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompt for the array size
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // 2. Accept each array element from the user
        int[] numbers = new int[size];
        System.out.println("Please enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // 3. Prompt the user to enter a Target Sum
        System.out.print("Enter the target sum to search for: ");
        int targetSum = scanner.nextInt();

        // 4. Use Brute Force (Nested Loops) to search for a matching pair
        boolean pairFound = false;

        System.out.println("\n----------------------------------");
        System.out.println("          SEARCH RESULTS          ");
        System.out.println("----------------------------------");

        // Outer loop selects the first element
        for (int i = 0; i < numbers.length; i++) {
            // Inner loop checks subsequent elements to avoid pairing an element with itself
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    // 5. If a pair is found, display details
                    System.out.println("Match Found!");
                    System.out.printf("Indices : %d and %d\n", i, j);
                    System.out.printf("Values  : %d and %d\n", numbers[i], numbers[j]);
                    System.out.printf("Equation: %d + %d = %d\n", numbers[i], numbers[j], targetSum);
                    pairFound = true;
                    
                    // Break out of both loops if you only want the *first* unique pair
                    break; 
                }
            }
            if (pairFound) break; 
        }

        // 6. If no pair exists, print an appropriate message
        if (!pairFound) {
            System.out.println("No unique pair exists in the array that sums to " + targetSum + ".");
        }
        System.out.println("----------------------------------");

        // Close the scanner resource
        scanner.close();
    }
}