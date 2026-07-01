import java.util.Scanner;
import java.util.Arrays;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of elements in the array: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Error: Invalid input. Please enter a valid integer for the array size.");
            scanner.close();
            return;
        }
        int size = scanner.nextInt();
        
        if (size <= 0) {
            System.out.println("Error: Array size must be a positive integer greater than 0.");
            scanner.close();
            return;
        }
        
        int[] numbers = new int[size];
        System.out.println("Please enter " + size + " integer elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element at index " + i + ": ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                System.out.print("Enter element at index " + i + ": ");
                scanner.next(); // discard non-integer input
            }
            numbers[i] = scanner.nextInt();
        }
        
        // Search through the array to determine the maximum value and its index
        int max = numbers[0];
        int maxIndex = 0;
        
        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }
        
        // Display results in a clear, professional format
        System.out.println("\n==================================");
        System.out.println("        FIND MAXIMUM RESULTS      ");
        System.out.println("==================================");
        System.out.println("Array entered: " + Arrays.toString(numbers));
        System.out.println("Maximum Value: " + max);
        System.out.println("Occurs at Index: " + maxIndex);
        System.out.println("==================================");
        
        scanner.close();
    }
}
