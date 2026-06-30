
import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Array size
        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        // Step 2: Fill array
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + i + ": ");
            arr[i] = input.nextInt();
        }

        // Step 3: Target sum
        System.out.print("Enter target sum: ");
        int target = input.nextInt();

        boolean found = false;

        // Step 4: Brute force search (nested loops)
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) { // ensures unique pairs
                if (arr[i] + arr[j] == target) {
                    System.out.println("\n=== Pair Found ===");
                    System.out.println("Index " + i + " (Value: " + arr[i] + ")");
                    System.out.println("Index " + j + " (Value: " + arr[j] + ")");
                    System.out.println(arr[i] + " + " + arr[j] + " = " + target);
                    found = true;
                }
            }
        }

        // Step 5: If no pair found
        if (!found) {
            System.out.println("\nNo pair found with sum " + target);
        }

        input.close();
    }
}