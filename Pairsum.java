import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Step 1: Ask for array size
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();
        
        // Step 2: Create the array
        int[] numbers = new int[size];
        
        // Step 3: Accept array elements
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        // Step 4: Ask for target sum
        System.out.print("Enter Target Sum: ");
        int target = scanner.nextInt();
        
        // Step 5: Brute Force Search (Nested Loops)
        boolean found = false;
        
        System.out.println("\n========== SEARCH RESULTS ==========");
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("Pair Found!");
                    System.out.println("Index " + i + " + Index " + j);
                    System.out.println(numbers[i] + " + " + numbers[j] + " = " + target);
                    found = true;
                    break;
                }
            }
            if (found) break;
        }
        
        if (!found) {
            System.out.println("No pair found that sums to " + target);
        }
        System.out.println("=====================================");
        
        scanner.close();
    }
}