import java.util.Scanner;

/**
 * Task 2: Interactive Pair Sum (Brute Force)
 *
 * Prompts the user for an array of integers and a target sum, then uses
 * the brute force (nested loop) algorithm to search for a unique pair of
 * numbers whose sum equals the target value.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompt the user for the array size
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        while (n <= 0) {
            System.out.print("Array size must be positive. Please enter again: ");
            n = scanner.nextInt();
        }

        // 2. Accept each array element from the user
        int[] arr = new int[n];
        System.out.println("Enter " + n + " integer element(s):");
        for (int i = 0; i < n; i++) {
            System.out.print("  Element[" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // 3. Prompt the user for the target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        // 4. Brute Force (Nested Loop) search for a matching pair
        boolean found = false;
        int firstIndex = -1, secondIndex = -1;

        outerLoop:
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break outerLoop;
                }
            }
        }

        // 5. / 6. Display the results
        System.out.println();
        System.out.println("===== Pair Sum: Results =====");
        if (found) {
            System.out.println("Pair found!");
            System.out.println("Index 1        : " + firstIndex);
            System.out.println("Index 2        : " + secondIndex);
            System.out.println("Value 1        : " + arr[firstIndex]);
            System.out.println("Value 2        : " + arr[secondIndex]);
            System.out.println("Equation       : " + arr[firstIndex] + " + " + arr[secondIndex]
                    + " = " + target);
        } else {
            System.out.println("No pair found whose sum equals " + target + ".");
        }
        System.out.println("==============================");

        scanner.close();
    }
}
