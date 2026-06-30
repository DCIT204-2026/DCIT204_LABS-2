import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Ask user for array size
        System.out.print("Enter number of elements: ");
        int size = input.nextInt();

        // Step 2: Create array
        int[] array = new int[size];

        // Step 3: Collect elements
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = input.nextInt();
        }

        // Step 4: Ask for target sum
        System.out.print("Enter target sum: ");
        int target = input.nextInt();

        // Step 5: Brute force search
        boolean found = false;
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (array[i] + array[j] == target) {
                    System.out.println("\nPair Found:");
                    System.out.println("Index " + i + " (Value " + array[i] + ")");
                    System.out.println("Index " + j + " (Value " + array[j] + ")");
                    System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + target);
                    found = true;
                }
            }
        }

        // Step 6: If no pair exists
        if (!found) {
            System.out.println("\nNo pair found with sum " + target);
        }
    }
}
