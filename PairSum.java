import java.util.Scanner;
public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

       
        int[] numbers = new int[size];

        
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        
        System.out.print("Enter the Target Sum to search for: ");
        int targetSum = scanner.nextInt();

        
        boolean found = false;
        System.out.println("\n--- Searching for Pairs ---");

        for (int i = 0; i < numbers.length; i++) {

            for (int j = i + 1; j < numbers.length; j++) {

                if (numbers[i] + numbers[j] == targetSum) {
                    System.out.println("Unique Pair Found!");
                    System.out.println("Index 1: " + i + " (Value: " + numbers[i] + ")");
                    System.out.println("Index 2: " + j + " (Value: " + numbers[j] + ")");
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + targetSum);

                    found = true;
                    break; // Stops the inner loop
                }
            }
            if (found) {
                break; // Stops the outer loop if a pair was found
            }
        }
        if (!found) {
            System.out.println("No unique pair exists whose sum equals " + targetSum + ".");
        }

    }
}
