import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Prompt user for array size
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();

        // Create array
        int[] numbers = new int[n];

        // Read array elements
        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < n; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = input.nextInt();
        }

        // Assume the first element is the maximum
        int max = numbers[0];
        int maxIndex = 0;

        // Search for the maximum value
        for (int i = 1; i < n; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }

        // Display the result
        System.out.println("\n========== RESULT ==========");
        System.out.println("Maximum Value : " + max);
        System.out.println("Index         : " + maxIndex);
        System.out.println("============================");

        // Close the Scanner
        input.close();
    }
}