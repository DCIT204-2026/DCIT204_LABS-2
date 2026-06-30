import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Get array size
        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        // Step 2: Fill array
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + i + ": ");
            arr[i] = input.nextInt();
        }

        // Step 3: Assume first element is max
        int max = arr[0];
        int maxIndex = 0;

        // Step 4: Find max value + index
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
                maxIndex = i;
            }
        }

        // Step 5: Output results
        System.out.println("\n=== Maximum Value Result ===");
        System.out.println("Maximum Value: " + max);
        System.out.println("Index: " + maxIndex);

        input.close();
    }
}