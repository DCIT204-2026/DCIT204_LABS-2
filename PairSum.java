import java.util.Scanner;
import java.util.Arrays;

public class PairSum {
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
        
        System.out.print("Enter the Target Sum: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Error: Please enter a valid integer for the target sum.");
            scanner.close();
            return;
        }
        int targetSum = scanner.nextInt();
        
        // Brute force search for a pair whose sum equals targetSum
        boolean found = false;
        int index1 = -1, index2 = -1;
        int val1 = 0, val2 = 0;
        
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (array[i] + array[j] == targetSum) {
                    index1 = i;
                    index2 = j;
                    val1 = array[i];
                    val2 = array[j];
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }
        
        // Print results in a clear and professional format
        System.out.println("\n=================================");
        System.out.println("        SEARCH RESULTS           ");
        System.out.println("=================================");
        System.out.println("Array elements: " + Arrays.toString(array));
        System.out.println("Target Sum    : " + targetSum);
        System.out.println("---------------------------------");
        
        if (found) {
            System.out.println("Pair Found!");
            System.out.println("Indices: " + index1 + " and " + index2);
            System.out.println("Values : " + val1 + " and " + val2);
            System.out.println("Equation: " + val1 + " + " + val2 + " = " + targetSum);
        } else {
            System.out.println("No pair with the target sum of " + targetSum + " exists in the array.");
        }
        System.out.println("=================================");
        
        scanner.close();
    }
}
