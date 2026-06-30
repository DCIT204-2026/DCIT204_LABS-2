import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Enter the Target Sum to search for: ");
        int targetSum = scanner.nextInt();

        boolean pairFound = false;
        System.out.println("\nSearching for pairs...");
        
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    System.out.println("\n=================================");
                    System.out.println("          PAIR FOUND!            ");
                    System.out.println("=================================");
                    System.out.println("Indices: [" + i + "] and [" + j + "]");
                    System.out.println("Values : " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + targetSum);
                    System.out.println("=================================");
                    pairFound = true;
                    break; 
                }
            }
            if (pairFound) {
                break;
            }
        }

        if (!pairFound) {
            System.out.println("\n[Notice] No pair of elements sums up to the target value of " + targetSum + ".");
        }

        scanner.close();
    }
}