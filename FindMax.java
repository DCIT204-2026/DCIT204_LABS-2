import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get array size
        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();

        // Create array
        int[] numbers = new int[size];

        // Input array elements
        System.out.println("\nEnter the array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = input.nextInt();
        }

        // Find maximum value and its index
        int max = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }

        // Display results
        System.out.println("\n===== RESULTS =====");
        System.out.println("Maximum Value : " + max);
        System.out.println("Index         : " + maxIndex);

        input.close();
    }
}



// Sample Output
// Enter the number of elements: 5

// Enter the array elements:
// Element [0]: 12
// Element [1]: 7
// Element [2]: 25
// Element [3]: 18
// Element [4]: 10

// ===== RESULTS =====
// Maximum Value : 25
// Index         : 2