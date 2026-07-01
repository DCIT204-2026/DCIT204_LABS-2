import java.util.Scanner;

public class PairSumBruteForce {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get array size
        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();

        int[] array = new int[size];

        // Input array elements
        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            array[i] = input.nextInt();
        }

        // Get target sum
        System.out.print("Enter the target sum: ");
        int target = input.nextInt();

        boolean found = false;

        // Brute Force search
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (array[i] + array[j] == target) {
                    System.out.println("\nPAIR FOUND:");
                    System.out.println("Index 1 : " + i);
                    System.out.println("Value 1 : " + array[i]);
                    System.out.println("Index 2 : " + j);
                    System.out.println("Value 2 : " + array[j]);
                    System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + target);

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("\nNo pair found whose sum equals " + target + ".");
        }

        input.close();
    }
}