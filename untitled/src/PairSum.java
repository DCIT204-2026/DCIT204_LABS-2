import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompt the user for the array size
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // 2. Accept each array element from the user
        int[] array = new int[size];
        System.out.println("Enter the " + size + " elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            array[i] = scanner.nextInt();
        }

        // 3. Prompt the user to enter a Target Sum
        System.out.print("Enter the Target Sum: ");
        int targetSum = scanner.nextInt();

        // 4. Use Nested Loops to search for a unique pair
        boolean pairFound = false;

        System.out.println("\n--- Searching for Pair ---");
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == targetSum) {
                    // 5. If a pair is found, display the indices, values, and equation
                    System.out.println("Pair found!");
                    System.out.println("Indices: [" + i + ", " + j + "]");
                    System.out.println("Values: " + array[i] + " and " + array[j]);
                    System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + targetSum);
                    pairFound = true;
                    break;
                }
            }
            if (pairFound) break;
        }

        // 6. If no pair exists, print an appropriate message which says 'No unique pair exists in the array whose sum equals'
        if (!pairFound) {
            System.out.println("No unique pair exists in the array whose sum equals " + targetSum + ".");
        }

        scanner.close();
    }
}