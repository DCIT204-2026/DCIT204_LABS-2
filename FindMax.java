import java.util.Arrays;
import java.util.Scanner;

public class FindMax {

    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Prompt for the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        // Basic validation to avoid a meaningless empty array
        while (n <= 0) {
            System.out.print("Array size must be positive. Please enter again: ");
            n = scanner.nextInt();
        }

        // Step 2: Create the array
        int[] arr = new int[n];

        // Step 3: Prompt the user to enter each element
        System.out.println("Enter " + n + " integer values:");
        for (int i = 0; i < n; i++) {
            System.out.print("  Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // Step 4: Search for the maximum value and its index
        int maxValue = arr[0];
        int maxIndex = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxValue = arr[i];
                maxIndex = i;
            }
        }
        
        // Step 5: Display the results in a clear, professional format
        System.out.println("\n==================================");
        System.out.println("           RESULTS SUMMARY         ");
        System.out.println("==================================");
        System.out.println("Array (Input): "+ Arrays.toString(arr));
        
        System.out.println("Maximum Value : " + maxValue);
        System.out.println("Found at Index: " + maxIndex);
        System.out.println("==================================");

        scanner.close();
    }
}