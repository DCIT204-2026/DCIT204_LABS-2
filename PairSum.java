import java.util.Scanner;
 
public class PairSum {
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        // Step 1: Get the array size
        System.out.print("Enter the number of elements in the array: ");
        int n = input.nextInt();
 
        // Step 2: Create and fill the array
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element at index " + i + ": ");
            numbers[i] = input.nextInt();
        }
 
        // Step 3: Get the target sum
        System.out.print("Enter the target sum: ");
        int target = input.nextInt();
 
        // Step 4: Brute force search (nested loop) for a matching pair
        boolean found = false;
 
        for (int i = 0; i < n && !found; i++) {
            for (int j = i + 1; j < n && !found; j++) {
                if (numbers[i] + numbers[j] == target) {
                    // Step 5: Display the pair details
                    System.out.println("\n--- Pair Found ---");
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Values: " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    found = true;
                }
            }
        }
 
        // Step 6: No pair found
        if (!found) {
            System.out.println("\nNo pair found that sums to " + target + ".");
        }
 
        input.close();
    }
}