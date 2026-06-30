import java.util.Scanner;


public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        // Step 2: Create the array
        int[] arr = new int[n];

        // Step 3: Collect each element from the user
        System.out.println("Enter " + n + " array elements:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // Step 4: Search for the maximum value and its index
        int maxValue = arr[0];
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            if (arr[i] > maxValue) {
                maxValue = arr[i];
                maxIndex = i;
            }
        }

        // Step 5: Display results
        System.out.println("\n==RESULT ==");
        System.out.println("Array Entered : " + java.util.Arrays.toString(arr));
        System.out.println("Maximum Value : " + maxValue);
        System.out.println("Found at Index: " + maxIndex);
        System.out.println("==");

        scanner.close();
    }
}
