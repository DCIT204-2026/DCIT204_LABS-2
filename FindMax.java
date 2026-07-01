import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ask for the array size
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        // Create the array
        int[] numbers = new int[size];

        // Read the array elements
        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Find the maximum value and its index
        int max = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }

        // Display the result
        System.out.println("\n===== Result =====");
        System.out.println("Maximum Value: " + max);
        System.out.println("Index: " + maxIndex);

        scanner.close();
    }
}