import java.util.Scanner; // Import Scanner class for user input

public class FindMax {

    public static void main(String[] args) {

        // Create a Scanner object to read input from the keyboard
        Scanner input = new Scanner(System.in);

        // Ask the user for the number of elements
        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        // Create an array of size n
        int[] arr = new int[n];

        // Prompt the user to enter the array elements
        System.out.println("Enter " + n + " elements:");

        // Loop to store each element in the array
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + i + ": ");
            arr[i] = input.nextInt();
        }

        // Assume the first element is the maximum
        int max = arr[0];

        // Assume the maximum value is at index 0
        int maxIndex = 0;

        // Loop through the remaining elements to find the maximum
        for (int i = 1; i < n; i++) {

            // If a larger value is found, update max and its index
            if (arr[i] > max) {
                max = arr[i];
                maxIndex = i;
            }
        }

        // Display the results
        System.out.println("\n===== RESULT =====");
        System.out.println("Maximum Value: " + max);
        System.out.println("Index Position: " + maxIndex);

        // Close the Scanner
        input.close();
    }
}