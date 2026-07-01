import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ask for the array size
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        // Create the array
        int[] numbers = new int[size];

        // Read the array elements
        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Ask for the target sum
        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        boolean found = false;

        // Brute-force search for a pair
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {

                if (numbers[i] + numbers[j] == target) {

                    System.out.println("\nPair Found!");
                    System.out.println("Index 1: " + i);
                    System.out.println("Value 1: " + numbers[i]);
                    System.out.println("Index 2: " + j);
                    System.out.println("Value 2: " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        // If no pair was found
        if (!found) {
            System.out.println("No pair found whose sum equals " + target + ".");
        }

        scanner.close();
    }
}