import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ask for array size
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        // Create array
        int[] numbers = new int[size];

        // Read array elements
        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Assume first element is the maximum
        int max = numbers[0];
        int maxIndex = 0;

        // Find maximum value
        for (int i = 1; i < size; i++) {

            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }

        }

        // Display result
        System.out.println("\n========== RESULT ==========");
        System.out.println("Maximum Value : " + max);
        System.out.println("Index         : " + maxIndex);
        System.out.println("============================");

        scanner.close();
    }
}