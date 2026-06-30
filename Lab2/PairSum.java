import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean runAgain = true;

        while (runAgain) {
            System.out.println("\n=== Pair Sum Search ===");
            int size = readPositiveInt(input, "Enter the number of elements: ");

            if (size < 2) {
                System.out.println("At least two elements are required to find a pair. Please try again.");
                runAgain = askToContinue(input);
                continue;
            }

            int[] numbers = new int[size];

            for (int i = 0; i < size; i++) {
                numbers[i] = readInt(input, "Enter element " + (i + 1) + ": ");
            }

            int target = readInt(input, "Enter target sum: ");

            boolean found = false;

            for (int i = 0; i < size - 1; i++) {
                for (int j = i + 1; j < size; j++) {
                    if (numbers[i] + numbers[j] == target) {
                        System.out.println("\nPair found!");
                        System.out.println("Index 1: " + i);
                        System.out.println("Index 2: " + j);
                        System.out.println("Value 1: " + numbers[i]);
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

            if (!found) {
                System.out.println("\nNo pair found that sums to the target value.");
            }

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
