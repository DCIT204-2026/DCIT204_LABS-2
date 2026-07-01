import java.util.Scanner;

public class PairSumBruteForce {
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

        // Get target sum
        System.out.print("\nEnter the target sum: ");
        int target = input.nextInt();

        boolean found = false;

        // Brute Force Search
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\n===== PAIR FOUND =====");
                    System.out.println("Index 1 : " + i);
                    System.out.println("Value 1 : " + numbers[i]);
                    System.out.println("Index 2 : " + j);
                    System.out.println("Value 2 : " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("\nNo pair of numbers adds up to the target sum.");
        }

        input.close();
    }
}



// Sample Output (Pair Found)
// Enter the number of elements: 6

// Enter the array elements:
// Element [0]: 2
// Element [1]: 7
// Element [2]: 11
// Element [3]: 15
// Element [4]: 3
// Element [5]: 6

// Enter the target sum: 9

// ===== PAIR FOUND =====
// Index 1 : 0
// Value 1 : 2
// Index 2 : 1
// Value 2 : 7
// Equation: 2 + 7 = 9
// Sample Output (No Pair Found)
// Enter the number of elements: 4

// Enter the array elements:
// Element [0]: 1
// Element [1]: 5
// Element [2]: 8
// Element [3]: 10

// Enter the target sum: 20

// No pair of numbers adds up to the target sum.