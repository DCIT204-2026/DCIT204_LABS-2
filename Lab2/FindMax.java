package Lab2;
import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Ask the user for the number of elements
        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();

        // Create the array
        int[] numbers = new int[size];

        // Get the array elements from the user
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Assume the first element is the largest
        int max = numbers[0];
        int maxIndex = 0;

        // Search for the largest value
        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }

        // Display the results
        System.out.println("\n========== RESULT ==========");
        System.out.println("Maximum value: " + max);
        System.out.println("Index of maximum value: " + maxIndex);

        // Close the Scanner
        input.close();
    }
}