import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        // Initialize the Scanner to read keyboard inputs
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("   Task 1: Find Maximum Value Algorithm  ");
        System.out.println("=========================================");

        // 1. Get the array size from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();
        
        // 2. Create an integer array of that exact size
        int[] numbers = new int[size];

        // 3. Prompt user for each array element one at a time
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element at index " + i + ": ");
            numbers[i] = scanner.nextInt(); // Saves the number at position i
        }

        // 4. Algorithm: Assume index 0 holds the max value initially
        int maxVal = numbers[0];
        int maxIndex = 0;
        
        // Loop through the rest of the array to find the true maximum
        for (int i = 1; i < size; i++) {
            if (numbers[i] > maxVal) {
                maxVal = numbers[i];    // Update the max value found
                maxIndex = i;           // Record the index position
            }
        }

        // 5. Display the results clearly
        System.out.println("\n-----------------------------------------");
        System.out.println("Execution Results:");
        System.out.println("-----------------------------------------");
        System.out.println("Maximum Value : " + maxVal);
        System.out.println("Found at Index: " + maxIndex);
        System.out.println("=========================================");
        
        scanner.close(); // Clean up resources
    }
}