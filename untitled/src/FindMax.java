import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompt the user to enter the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // 2. Create an integer array of that size
        int[] array = new int[size];

        // 3. Prompt the user to enter each array element one at a time
        System.out.println("Enter the " + size + " elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            array[i] = scanner.nextInt();
        }

        // 4. Search through the array to find the max value and its index
        int maxValue = array[0];
        int maxIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i];
                maxIndex = i;
            }
        }

        // 5. Display the results in a professional format
        System.out.println("\n--- Results ---");
        System.out.println("The maximum value in the array is: " + maxValue);
        System.out.println("The maximum value occurs at index: " + maxIndex);

        scanner.close();
    }
}