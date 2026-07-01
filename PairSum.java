import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ask for array size
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        // Read array elements
        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Read target sum
        System.out.print("\nEnter the target sum: ");
        int target = scanner.nextInt();

        boolean found = false;

        // Brute Force Search
        for (int i = 0; i < size - 1; i++) {

            for (int j = i + 1; j < size; j++) {

                if (numbers[i] + numbers[j] == target) {

                    System.out.println("\n========== PAIR FOUND ==========");
                    System.out.println("Index 1 : " + i);
                    System.out.println("Value   : " + numbers[i]);

                    System.out.println();

                    System.out.println("Index 2 : " + j);
                    System.out.println("Value   : " + numbers[j]);

                    System.out.println();

                    System.out.println("Equation:");
                    System.out.println(numbers[i] + " + " + numbers[j] + " = " + target);
                    System.out.println("================================");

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