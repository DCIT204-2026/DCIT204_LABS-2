import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Step 1: Get array size
        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        // Step 2: Input array elements
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + i + ": ");
            arr[i] = input.nextInt();
        }

        // Step 3: Initialize max
        int max = arr[0];
        int maxIndex = 0;

        // Step 4: Find maximum
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
                maxIndex = i;
            }
        }

        // Step 5: Output result
        System.out.println("\n===== RESULT =====");
        System.out.println("Maximum value: " + max);
        System.out.println("Index position: " + maxIndex);

        input.close();
    }
}
