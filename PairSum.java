import java.util.Scanner;


public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Pair Sum Brute Force Program");


        System.out.print("\nEnter the number of elements: ");
        int size = scanner.nextInt();

        if (size < 2) {
            System.out.println("Error: Array must have at least 2 elements to find a pair.");
            scanner.close();
            return;
        }

        int[] array = new int[size];

        System.out.println("\nEnter " + size + " integer(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        System.out.print("\nEnter the Target Sum: ");
        int targetSum = scanner.nextInt();


        boolean pairFound = false;

        System.out.println("Results");

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == targetSum) {
                    // Step 5: Display the pair if found
                    System.out.println("  Pair Found!");
                    System.out.println("  Index [" + i + "] = " + array[i]);
                    System.out.println("  Index [" + j + "] = " + array[j]);
                    System.out.println("  Equation: " + array[i] + " + " + array[j] + " = " + targetSum);
                    pairFound = true;
                    break;
                }
            }
            if (pairFound) break;
        }

        if (!pairFound) {
            System.out.println("  No pair found that adds up to " + targetSum + ".");
        }

        scanner.close();
    }
}