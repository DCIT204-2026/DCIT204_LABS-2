import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean runAgain = true;

        while (runAgain) {
            System.out.println("\n=== Find Maximum ===");
            int size = readPositiveInt(input, "Enter the number of elements: ");

            if (size <= 0) {
                System.out.println("The array is empty. Please try again.");
                runAgain = askToContinue(input);
                continue;
            }

            int[] numbers = new int[size];

            for (int i = 0; i < size; i++) {
                numbers[i] = readInt(input, "Enter element " + (i + 1) + ": ");
            }

            int maxValue = numbers[0];
            int maxIndex = 0;

            for (int i = 1; i < size; i++) {
                if (numbers[i] > maxValue) {
                    maxValue = numbers[i];
                    maxIndex = i;
                }
            }

            System.out.println("\nMaximum value: " + maxValue);
            System.out.println("Index of maximum value: " + maxIndex);

            runAgain = askToContinue(input);
        }

        System.out.println("\nThank you for using the program.");
        input.close();
    }

    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!input.hasNext()) {
                System.out.println("\nNo more input available. Exiting.");
                System.exit(0);
            }
            if (input.hasNextInt()) {
                return input.nextInt();
            }
            System.out.println("Invalid input. Please enter a whole number.");
            input.next();
        }
    }

    private static int readPositiveInt(Scanner input, String prompt) {
        while (true) {
            int value = readInt(input, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Please enter a positive number.");
        }
    }

    private static boolean askToContinue(Scanner input) {
        while (true) {
            System.out.print("Do you want to run again? (y/n): ");
            if (!input.hasNext()) {
                System.out.println("\nNo more input available. Exiting.");
                System.exit(0);
            }
            String choice = input.next().trim().toLowerCase();

            if (choice.equals("y") || choice.equals("yes")) {
                return true;
            } else if (choice.equals("n") || choice.equals("no")) {
                return false;
            }

            System.out.println("Please enter 'y' for yes or 'n' for no.");
        }
    }
}
