import java.util.Scanner;

public class PairSumFinder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get array size
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        while (size <= 0) {
            System.out.print("Please enter a positive number: ");
            size = scanner.nextInt();
        }

        // Step 2: Get array elements
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3: Get target sum
        System.out.print("Enter the Target Sum: ");
        int targetSum = scanner.nextInt();

        // Step 4: Brute Force (Nested Loop) search
        boolean found = false;

        for (int i = 0; i < numbers.length && !found; i++) {
            for (int j = i + 1; j < numbers.length && !found; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    // Step 5: Display the matching pair
                    System.out.println("\n----- Match Found -----");
                    System.out.println("Index " + i + " and Index " + j);
                    System.out.println("Values: " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + targetSum);
                    found = true;
                }
            }
        }

        // Step 6: No match found
        if (!found) {
            System.out.println("\nNo pair was found that adds up to " + targetSum + ".");
        }

        scanner.close();
    }
}