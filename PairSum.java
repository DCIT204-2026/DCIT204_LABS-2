import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1. Get array size
        System.out.print("Enter the size of the array: ");
        int size = input.nextInt();

        int[] arr = new int[size];

        // 2. Input array elements
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            arr[i] = input.nextInt();
        }

        // 3. Get target sum
        System.out.print("Enter target sum: ");
        int target = input.nextInt();

        boolean found = false;

        // 4. Brute force search (nested loops)
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {

                if (arr[i] + arr[j] == target) {

                    System.out.println("\nPair Found!");
                    System.out.println("Index " + i + " (Value: " + arr[i] + ")");
                    System.out.println("Index " + j + " (Value: " + arr[j] + ")");
                    System.out.println(arr[i] + " + " + arr[j] + " = " + target);

                    found = true;
                }
            }
        }

        // 5. If no pair found
        if (!found) {
            System.out.println("\nNo pair found with sum " + target);
        }

        input.close();
    }
}