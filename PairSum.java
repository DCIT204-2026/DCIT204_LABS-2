import java.util.Scanner;

/**
 * DCIT 204 - Lab 2, Task 2
 * Interactive Pair Sum (Brute Force)
 *
 * Prompts the user for an array of integers and a target sum, then
 * uses a brute-force nested-loop search to find a pair of elements
 * whose values add up to the target.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        while (n <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            n = scanner.nextInt();
        }

        int[] arr = new int[n];

        // Step 2: Get each element from the user
        System.out.println("Enter " + n + " integer values:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // Step 3: Get the target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 4: Brute Force (Nested Loop) search
        boolean found = false;
        int firstIndex = -1, secondIndex = -1;

        for (int i = 0; i < arr.length && !found; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break;
                }
            }
        }

        // Step 5: Display the results
        System.out.println("\n===== Pair Sum Results =====");
        if (found) {
            System.out.println("Pair Found!");
            System.out.println("Index 1: " + firstIndex + " -> Value: " + arr[firstIndex]);
            System.out.println("Index 2: " + secondIndex + " -> Value: " + arr[secondIndex]);
            System.out.println("Equation: " + arr[firstIndex] + " + " + arr[secondIndex] + " = " + target);
        } else {
            System.out.println("No pair found that sums to " + target + ".");
        }
        System.out.println("=============================");

        scanner.close();
    }
}
