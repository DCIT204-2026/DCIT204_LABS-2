import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

       
        int[] numbers = new int[size];
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Enter the Target Sum: ");
        int targetSum = scanner.nextInt();

    
        boolean pairFound = false;

   
        for (int i = 0; i < numbers.length; i++) {
           
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    // 5. Display results if a pair is found
                    System.out.println("\n--- Pair Found! ---");
                    System.out.println("Indices: [" + i + "] and [" + j + "]");
                    System.out.println("Values: " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + targetSum);
                    
                    pairFound = true;
                    break;
                }
            }
            if (pairFound) {
                break; 
            }
        }

     
        if (!pairFound) {
            System.out.println("\nNo pair exists in the array that adds up to " + targetSum + ".");
        }

        scanner.close();
    }
}