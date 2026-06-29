import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		
		System.out.println("-----Interactive Pair Sum (Brute Force)-----");

        //Prompt the user for array size
        System.out.print("Enter the array size: ");
        int size = scanner.nextInt();

        //Accept each array element from the user
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            arr[i] = scanner.nextInt();
        }

        //Prompt the user for Target Sum
        System.out.print("Enter Target Sum: ");
        int targetSum = scanner.nextInt();

					System.out.println("\n--------------------------------------------");
					System.out.println("              Search Results               ");
					System.out.println("--------------------------------------------");

        boolean pairFound = false;

        // 4. Brute Force (Nested Loop) Search
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (arr[i] + arr[j] == targetSum) {

                    System.out.println("Matching Pair Found!");
                    System.out.println("Index 1: " + i + " (Value: " + arr[i] + ")");
                    System.out.println("Index 2: " + j + " (Value: " + arr[j] + ")");
                    System.out.println("Equation: " + arr[i] + " + " + arr[j] + " = " + targetSum);
                    pairFound = true;
                    break; // Stop checking inner loop if unique pair is found
                }
            }
            if (pairFound) break; // Exit outer loop
        }

        // 5. Handling case where no pair is found
        if (!pairFound) {
            System.out.println("No distinct pair exists whose sum equals " + targetSum + ".");
        }
		
		System.out.println("--------------------------------------------");
        scanner.close();
    }
}