import java.util.Scanner;

public class PairSumBruteForce {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Prompt for array size
        System.out.print("Enter the number of elements in the array: ");
        int size = input.nextInt();

        // Create array
        int[] numbers = new int[size];

        // Accept array elements
        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = input.nextInt();
        }

        // Prompt for target sum
        System.out.print("\nEnter the Target Sum: ");
        int target = input.nextInt();

        boolean found = false;

        // Brute Force Search
        for (int i = 0; i < size; i++) {

            for (int j = i + 1; j < size; j++) {

                if (numbers[i] + numbers[j] == target) {

                    System.out.println("\n=================================");
                    System.out.println("       PAIR FOUND");
                    System.out.println("=================================");
                    System.out.println("Index 1 : " + i);
                    System.out.println("Value 1 : " + numbers[i]);
                    System.out.println();
                    System.out.println("Index 2 : " + j);
                    System.out.println("Value 2 : " + numbers[j]);
                    System.out.println();
                    System.out.println("Equation: "
                            + numbers[i] + " + "
                            + numbers[j] + " = "
                            + target);
                    System.out.println("=================================");

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        // If no pair exists
        if (!found) {
            System.out.println("\nNo pair of numbers adds up to the target sum.");
        }

        input.close();
    }
}
