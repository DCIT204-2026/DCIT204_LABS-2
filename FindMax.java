import java.util.Scanner;
import java.util.Arrays;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("   Task 1: Find Maximum Value Algorithm  ");
        System.out.println("=========================================");
        
        int size = 0;
        while (true) {
            System.out.print("Enter the number of elements in the array: ");
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                if (size > 0) {
                    break;
                } else {
                    System.out.println("Error: Array size must be a positive integer.");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
        
        int[] array = new int[size];
        System.out.println("\nEnter " + size + " array elements:");
        
        for (int i = 0; i < size; i++) {
            while (true) {
                System.out.print("Enter element " + (i + 1) + ": ");
                if (scanner.hasNextInt()) {
                    array[i] = scanner.nextInt();
                    break;
                } else {
                    System.out.println("Error: Invalid input. Please enter an integer.");
                    scanner.next();
                }
            }
        }
        
        int maxVal = array[0];
        int maxIndex = 0;
        for (int i = 1; i < size; i++) {
            if (array[i] > maxVal) {
                maxVal = array[i];
                maxIndex = i;
            }
        }
        
        System.out.println("\n-----------------------------------------");
        System.out.println("             SEARCH RESULTS              ");
        System.out.println("-----------------------------------------");
        System.out.println("Array entered: " + Arrays.toString(array));
        System.out.println("Maximum Value: " + maxVal);
        System.out.println("Index of Max : " + maxIndex);
        System.out.println("-----------------------------------------");
        
        scanner.close();
    }
}
