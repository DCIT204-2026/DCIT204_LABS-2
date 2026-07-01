import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Prompt the user for the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Create the array
        int[] numbers = new int[size];

        // Read array elements from the user
        System.out.println("Enter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Assume the first element is the maximum
        int max = numbers[0];
        int maxIndex = 0;

        // Search for the maximum value and its index
        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }

        // Display the results
        System.out.println("\n========== RESULT ==========");
        System.out.println("Maximum Value : " + max);
        System.out.println("Index         : " + maxIndex);

        scanner.close();
    }
}