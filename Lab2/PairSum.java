import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        // Step 1: Prompt for the array size
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();
 
        while (n <= 0) {
            System.out.print("Array size must be positive. Enter again: ");
            n = scanner.nextInt();
        }
 
        // Step 2: Create the array and collect elements
        int[] numbers = new int[n];
        System.out.println("\nEnter " + n + " integer value(s):");
        for (int i = 0; i < n; i++) {
            System.out.print("  Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }
 
        // Step 3: Prompt for the target sum
        System.out.print("\nEnter the Target Sum: ");
        int target = scanner.nextInt();
 
        // Step 4: Brute force (nested loop) search for a matching pair
        boolean found = false;
        int firstIndex = -1;
        int secondIndex = -1;
 
        outerLoop:
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    found = true;
                    firstIndex = i;
                    secondIndex = j;
                    break outerLoop;
                }
            }
        }
 
        // Step 5: Display the results
        System.out.println("\n===== RESULT =====");
        if (found) {
            System.out.println("Pair Found!");
            System.out.println("Indices : " + firstIndex + " and " + secondIndex);
            System.out.println("Values  : " + numbers[firstIndex] + " and " + numbers[secondIndex]);
            System.out.println("Equation: " + numbers[firstIndex] + " + " + numbers[secondIndex]
                    + " = " + target);
        } else {
            System.out.println("No pair of numbers in the array sums to " + target + ".");
        }
        System.out.println("===================");
 
        scanner.close();
    }
}
