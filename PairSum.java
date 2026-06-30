import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // To Get the array size
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();

        // to make sure array size is greater than 0
        if (n <= 0) { 
            System.out.println("Array size must be greater than 0");
            scanner.close();
            return;
        }

        // Create and fill array with user input
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // Get target sum from user
        System.out.print("\nEnter a Target Sum: ");
        int target = scanner.nextInt();

        // Brute force search using nested loops
        boolean found = false;

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {

                    //  Display results clearly
                    System.out.println("\n--- Pair Found ---");
                    System.out.println("Indices       : [" + i + "] and [" + j + "]");
                    System.out.println("Values        : " + arr[i] + " and " + arr[j]);
                    System.out.println("Equation      : " + arr[i] + " + " + arr[j] + " = " + target);
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        // If no pair is found, print this message
        if (!found) {
            System.out.println("\nNo pair found that sums to " + target + ".");
        }

        scanner.close();
    }
}