import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();
        
        int[] array = new int[size];
        
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            array[i] = scanner.nextInt();
        }
        
        System.out.print("Enter the Target Sum: ");
        int targetSum = scanner.nextInt();
        
        boolean pairFound = false;
        
        System.out.println("\n--- Results ---");
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (array[i] + array[j] == targetSum) {
                    System.out.println("Pair Found!");
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Values: " + array[i] + " and " + array[j]);
                    System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + targetSum);
                    pairFound = true;
                    break;
                }
            }
            if (pairFound) break;
        }
        
        if (!pairFound) {
            System.out.println("No pair exists whose sum equals " + targetSum);
        }
        
        scanner.close();
    }
}