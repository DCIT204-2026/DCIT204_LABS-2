import java.util.Scanner;
import java.util.Arrays;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of elements in the array: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Error: Please enter a valid integer for the array size.");
            scanner.close();
            return;
        }
        int size = scanner.nextInt();
        
        if (size <= 0) {
            System.out.println("Error: Array size must be a positive integer greater than 0.");
            scanner.close();
            return;
        }
        
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element at index " + i + ": ");
            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid integer.");
                scanner.close();
                return;
            }
            array[i] = scanner.nextInt();
        }
        
        // Find maximum value and its index
        int max = array[0];
        int maxIndex = 0;
        for (int i = 1; i < size; i++) {
            if (array[i] > max) {
                max = array[i];
                maxIndex = i;
            }
        }
        
        // Print results in a clear and professional format
        System.out.println("\n=================================");
        System.out.println("        SEARCH RESULTS           ");
        System.out.println("=================================");
        System.out.println("Array elements: " + Arrays.toString(array));
        System.out.println("Maximum Value : " + max);
        System.out.println("Found at Index: " + maxIndex);
        System.out.println("=================================");
        
        scanner.close();
    }
}
