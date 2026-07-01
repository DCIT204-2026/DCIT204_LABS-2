import java.util.Scanner;

public class FindMaximum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Prompt user for array size
        System.out.print("Enter the number of elements in the array: ");
        int size = input.nextInt();

        // Create array
        int[] numbers = new int[size];

        // Accept array elements
        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = input.nextInt();
        }

        // Assume first element is maximum
        int max = numbers[0];
        int maxIndex = 0;

        // Search for maximum value
        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }

        // Display results
        System.out.println("\n=================================");
        System.out.println("      FIND MAXIMUM RESULT");
        System.out.println("=================================");
        System.out.println("Maximum Value : " + max);
        System.out.println("Index         : " + maxIndex);
        System.out.println("=================================");

        input.close();
    }
}
