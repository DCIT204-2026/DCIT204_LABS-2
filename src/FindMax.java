import java.util.Scanner;


public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Find Maximum Value Program");


        // Step 1: Get array size from user
        System.out.print("\nEnter the number of elements: ");
        int size = scanner.nextInt();

        // Validate that the size is at least 1
        if (size <= 0) {
            System.out.println("Error: Array size must be a positive integer.");
            scanner.close();
            return;
        }

        // Step 2: Create and populate the array
        int[] array = new int[size];

        System.out.println("\nEnter " + size + " integer(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        // Step 3: Find the maximum value and its index
        int maxValue = array[0];   // Assume first element is the max
        int maxIndex = 0;          // Track the index of the max

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i];   // Update max value
                maxIndex = i;          // Update index of max
            }
        }

        // Step 4: Display the results

        System.out.println("Results");

        System.out.println("  Maximum Value : " + maxValue);
        System.out.println("  Found at Index: " + maxIndex);


        scanner.close();
    }
}