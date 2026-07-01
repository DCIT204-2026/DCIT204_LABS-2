 import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask the user for the array size
        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();

        // Create the array
        int[] numbers = new int[size];

        // Read the array elements
        System.out.println("Enter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = input.nextInt();
        }

        // Assume the first element is the maximum
        int max = numbers[0];
        int index = 0;

        // Search for the maximum value
        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                index = i;
            }
        }

        // Display the result
        System.out.println("\n===== Result =====");
        System.out.println("Maximum Value: " + max);
        System.out.println("Index of Maximum Value: " + index);

        input.close();
    }
}