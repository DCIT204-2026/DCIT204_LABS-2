import java.util.Scanner;
import java.util.Arrays;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("   Task 2: Interactive Pair Sum (BF)     ");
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
        
        int target = 0;
        while (true) {
            System.out.print("\nEnter the target sum: ");
            if (scanner.hasNextInt()) {
                target = scanner.nextInt();
                break;
            } else {
                System.out.println("Error: Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
        
        boolean found = false;
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (array[i] + array[j] == target) {
                    System.out.println("\n-----------------------------------------");
                    System.out.println("             PAIR SUM FOUND              ");
                    System.out.println("-----------------------------------------");
                    System.out.println("Array entered: " + Arrays.toString(array));
                    System.out.println("Target Sum   : " + target);
                    System.out.println("Indices      : Index " + i + " and Index " + j);
                    System.out.println("Values       : " + array[i] + " and " + array[j]);
                    System.out.println("Equation     : " + array[i] + " + " + array[j] + " = " + target);
                    System.out.println("-----------------------------------------");
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }
        
        if (!found) {
            System.out.println("\n-----------------------------------------");
            System.out.println("           NO MATCHING PAIR              ");
            System.out.println("-----------------------------------------");
            System.out.println("No unique pair of elements sums up to the target value of " + target + ".");
            System.out.println("-----------------------------------------");
        }
        
        scanner.close();
    }
}
