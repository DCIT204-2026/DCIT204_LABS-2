import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = readPositiveInt(scanner);

        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            numbers[i] = readInt(scanner);
        }

        int maxValue = numbers[0];
        int maxIndex = 0;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        System.out.println();
        System.out.println("=== Find Maximum Result ===");
        System.out.println("Array size: " + size);
        System.out.println("Maximum value: " + maxValue);
        System.out.println("Index of maximum value: " + maxIndex);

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
