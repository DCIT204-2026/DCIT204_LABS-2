import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            System.out.print("Enter the number of elements in the array: ");
            int n = input.nextInt();

            int[] numbers = new int[n];

            System.out.println("\nEnter the array elements:");

            for (int i = 0; i < n; i++) {
                System.out.print("Element " + i + ": ");
                numbers[i] = input.nextInt();
            }

            System.out.print("\nEnter the Target Sum: ");
            int target = input.nextInt();

            boolean found = false;

            for (int i = 0; i < n - 1; i++) {
                for (int j = i + 1; j < n; j++) {

                    if (numbers[i] + numbers[j] == target) {

                        System.out.println("\nPAIR FOUND");
                        System.out.println("Index 1: " + i);
                        System.out.println("Value 1: " + numbers[i]);

                        System.out.println("Index 2: " + j);
                        System.out.println("Value 2: " + numbers[j]);

                        System.out.println("\nEquation:");
                        System.out.println(numbers[i] + " + " + numbers[j] + " = " + target);

                        found = true;
                        break;
                    }
                }

                if (found) {
                    break;
                }
            }

            if (!found) {
                System.out.println("\nNo pair found whose sum equals " + target);
            }
        }
    }
}