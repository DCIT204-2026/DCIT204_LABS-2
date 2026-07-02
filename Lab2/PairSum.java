import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        // Step 2: Create the array
        int[] numbers = new int[n];

        // Step 3: Collect array elements from the user
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element at index " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Step 4: Get the target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 5: Brute Force (Nested Loop) search for a matching pair
        boolean found = false;

        for (int i = 0; i < n && !found; i++) {
            for (int j = i + 1; j < n && !found; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\n--- Pair Sum Results ---");
                    System.out.println("Pair Found!");
                    System.out.println("Index " + i + " and Index " + j);
                    System.out.println("Values: " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    found = true;
                }
            }
        }

        // Step 6: No pair found
        if (!found) {
            System.out.println("\n--- Pair Sum Results ---");
            System.out.println("No pair of numbers in the array sums up to " + target + ".");
        }

        scanner.close();
    }
}
