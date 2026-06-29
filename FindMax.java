import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Prompt the user for the array size
        System.out.print("Enter the number of elements in the array: ");
        int size = input.nextInt();

        // Create the array
        int[] numbers = new int[size];

        // Read array elements
        System.out.println("\nEnter the array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = input.nextInt();
        }

        // Assume the first element is the largest
        int maxValue = numbers[0];
        int maxIndex = 0;

        // Search for the largest value
        for (int i = 1; i < size; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // Display results
        System.out.println("\n=================================");
        System.out.println("        SEARCH RESULTS");
        System.out.println("=================================");
        System.out.println("Largest Value : " + maxValue);
        System.out.println("Index         : " + maxIndex);
        System.out.println("=================================");

        input.close();
    }
}