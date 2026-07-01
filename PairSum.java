import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n");
        System.out.println("      PAIR SUM (BRUTE FORCE)");
        System.out.println("\n");

        // Get array size
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        // Read array elements
        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Get target sum
        System.out.print("\nEnter the Target Sum: ");
        int target = scanner.nextInt();

        boolean found = false;

        // Brute Force Pair Search
        for (int i = 0; i < size - 1; i++) {

            for (int j = i + 1; j < size; j++) {

                if (numbers[i] + numbers[j] == target) {

                    System.out.println("\nPAIR FOUND");
                    System.out.println("Index 1 : " + i);
                    System.out.println("Value 1 : " + numbers[i]);
                    System.out.println("Index 2 : " + j);
                    System.out.println("Value 2 : " + numbers[j]);
                    System.out.println();
                    System.out.println(numbers[i] + " + " + numbers[j] + " = " + target);
                    System.out.println("\n");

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

        scanner.close();
    }
}