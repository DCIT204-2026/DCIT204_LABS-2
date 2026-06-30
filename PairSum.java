import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = readPositiveInt(scanner);

        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            numbers[i] = readInt(scanner);
        }

        System.out.print("Enter the target sum: ");
        int targetSum = readInt(scanner);

        int foundI = -1;
        int foundJ = -1;
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    foundI = i;
                    foundJ = j;
                    break;
                }
            }
            if (foundI != -1) {
                break;
            }
        }

        System.out.println();
        if (foundI != -1) {
            System.out.println("=== Pair Sum Result ===");
            System.out.println("Pair found:");
            System.out.println("Index 1: " + foundI + " (value = " + numbers[foundI] + ")");
            System.out.println("Index 2: " + foundJ + " (value = " + numbers[foundJ] + ")");
            System.out.println("Equation: " + numbers[foundI] + " + " + numbers[foundJ] + " = " + targetSum);
        } else {
            System.out.println("No unique pair of numbers in the array adds up to " + targetSum + ".");
        }

        scanner.close();
    }

    private static int readPositiveInt(Scanner scanner) {
        while (true) {
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                if (value > 0) {
                    return value;
                }
                System.out.print("Please enter a positive integer: ");
            } else {
                scanner.next();
                System.out.print("Invalid input. Please enter a positive integer: ");
            }
        }
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            scanner.next();
            System.out.print("Invalid input. Please enter an integer: ");
        }
    }
}
