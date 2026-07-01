import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: get array size
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();

        // Step 2: create and fill the array
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3: get the target sum
        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        // Step 4: brute force nested loop search
        boolean found = false;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\n--- Results ---");
                    System.out.println("Pair found at indices " + i + " and " + j);
                    System.out.println("Values: " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        // Step 6: no pair exists
        if (!found) {
            System.out.println("\n--- Results ---");
            System.out.println("No pair found that sums to " + target + ".");
        }

        scanner.close();
    }
}
