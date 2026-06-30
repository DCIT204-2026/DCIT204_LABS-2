import java.util.Scanner; // Import Scanner class for user input

public class PairSum {

    public static void main(String[] args) {

        // Create a Scanner object to read keyboard input
        Scanner input = new Scanner(System.in);

        // Ask the user for the size of the array
        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        // Create an integer array
        int[] arr = new int[n];

        // Ask the user to enter the array elements
        System.out.println("Enter " + n + " elements:");

        // Store each element in the array
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + i + ": ");
            arr[i] = input.nextInt();
        }

        // Ask the user for the target sum
        System.out.print("Enter target sum: ");
        int target = input.nextInt();

        // Variable to check whether a pair is found
        boolean found = false;

        // Brute-force search using nested loops
        for (int i = 0; i < n; i++) {

            // Start j at i + 1 to avoid comparing an element with itself
            // and to avoid checking the same pair twice
            for (int j = i + 1; j < n; j++) {

                // Check if the sum of the two elements equals the target
                if (arr[i] + arr[j] == target) {

                    System.out.println("\n===== PAIR FOUND =====");
                    System.out.println("Index 1: " + i + " (Value: " + arr[i] + ")");
                    System.out.println("Index 2: " + j + " (Value: " + arr[j] + ")");
                    System.out.println("Equation: " + arr[i] + " + " + arr[j] + " = " + target);

                    // A matching pair has been found
                    found = true;
                }
            }
        }

        // If no matching pair exists
        if (!found) {
            System.out.println("\nNo pair found whose sum equals " + target);
        }

        // Close the Scanner
        input.close();
    }
}