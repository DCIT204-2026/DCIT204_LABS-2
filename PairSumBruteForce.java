import java.util.Scanner;

public class PairSumBruteForce {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        System.out.println("Please enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Enter the Target Sum to search for: ");
        int targetSum = scanner.nextInt();

        boolean pairFound = false;
        

        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    System.out.println("Pair Found!");
                    System.out.printf("• Indices: %d and %d%n", i, j);
                    System.out.printf("• Values : %d and %d%n", numbers[i], numbers[j]);
                    System.out.printf("• Equation: %d + %d = %d%n", numbers[i], numbers[j], targetSum);
                    pairFound = true;
                    
                    break; 
                }
            }
            if (pairFound) {
                break; 
            }
        }

        if (!pairFound) {
            System.out.println("No pair exists in the array that sums up to " + targetSum + ".");
        }

        scanner.close();
    }
}