import java.util.Scanner;

/**
 * PairSum.java
 *
 * Reads an array of integers and a target sum from the user,
 * then uses a brute-force (nested loop) search to find a unique
 * pair of elements whose values add up to the target.
 *
 * Time Complexity: O(n^2) - for every element i, we check every
 * later element j, giving us roughly n*(n-1)/2 comparisons.
 * Space Complexity: O(n) - for storing the array.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        // Step 2: Create the array
        int[] arr = new int[n];

        // Step 3: Collect each element from the user
        System.out.println("Enter " + n + " array elements:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // Step 4: Get the target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 5: Brute-force nested loop search
        boolean found = false;

        outerLoop:
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("\n== PAIR FOUND ==");
                    System.out.println("Indices : " + i + " and " + j);
                    System.out.println("Values  : " + arr[i] + " and " + arr[j]);
                    System.out.println("Equation: " + arr[i] + " + " + arr[j] + " = " + target);
                    System.out.println("===");
                    found = true;
                    break outerLoop;
                }
            }
        }

        // Step 6: Handle the no-pair-found case
        if (!found) {
            System.out.println("\nNo pair found that sums to " + target + ".");
        }

        scanner.close();
    }
}
