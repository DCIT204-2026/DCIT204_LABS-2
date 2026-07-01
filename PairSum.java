import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Prompt user for array size
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();

        // Create array
        int[] numbers = new int[n];

        // Read array elements
        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < n; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = input.nextInt();
        }

        // Prompt user for target sum
        System.out.print("\nEnter the target sum: ");
        int target = input.nextInt();

        // Variable to check if a pair is found
        boolean found = false;

        // Brute Force Pair Sum Search
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (numbers[i] + numbers[j] == target) {

                    System.out.println("\n========== RESULT ==========");
                    System.out.println("Pair Found!");
                    System.out.println("Index 1 : " + i);
                    System.out.println("Value 1 : " + numbers[i]);
                    System.out.println("Index 2 : " + j);
                    System.out.println("Value 2 : " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    System.out.println("============================");

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        // If no pair is found
        if (!found) {
            System.out.println("\nNo pair found whose sum equals " + target + ".");
        }

        // Close Scanner
        input.close();
    }
}