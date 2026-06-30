import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Array size must be a positive integer.");
            scanner.close();
            return;
        }

        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            values[i] = scanner.nextInt();
        }

        int maxValue = values[0];
        int maxIndex = 0;
        for (int i = 1; i < values.length; i++) {
            if (values[i] > maxValue) {
                maxValue = values[i];
                maxIndex = i;
            }
        }

        System.out.println();
        System.out.println("=== Find Maximum Result ===");
        System.out.println("Maximum value: " + maxValue);
        System.out.println("Index of maximum value: " + maxIndex);

        scanner.close();
    }
}
