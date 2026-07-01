import java.util.Scanner;

// Lab 2 - PairSum
// Student: Issaka Sa-ad Timbilla | ID: 22410530

public class PairSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many elements? ");
        int n = input.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            System.out.print("  [" + i + "]: ");
            numbers[i] = input.nextInt();
        }

        System.out.print("Target sum: ");
        int target = input.nextInt();

        boolean found = false;

        // check every pair using nested loops (brute force O(n^2))
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\nPair found: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    System.out.println("Indices: [" + i + "] and [" + j + "]");
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        if (!found) {
            System.out.println("\nNo pair adds up to " + target + ".");
        }

        input.close();
    }
}
