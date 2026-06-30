import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // to get array size
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt(); //Array size must be greater than 0
        
        // to make sure array size is greater than 0
        if (n <= 0) {
            System.out.println("Array size must be greater than 0");
            scanner.close();
            return;
        }

        // creating array
        int[] arr = new int[n];

        // Fill array with user input
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // Find maximum value and its index
        int maxValue = arr[0];
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            if (arr[i] > maxValue) {
                maxValue = arr[i];
                maxIndex = i;
            }
        }

        //Show results
        System.out.println("\n--- FINAL ANSWER ---");
        System.out.println("Maximum Value : " + maxValue);
        System.out.println("It is found at Index: " + maxIndex);

        scanner.close();
    }
}