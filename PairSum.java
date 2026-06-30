import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1 & 2: Get array size and elements
        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }

        // 3: Prompt for Target Sum
        System.out.print("Enter the Target Sum: ");
        int target = input.nextInt();
        boolean found = false;

        // 4: Brute Force Search (Nested Loop)
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (arr[i] + arr[j] == target) {
                    // 5: Display results
                    System.out.println("Pair found: " + arr[i] + " + " + arr[j] + " = " + target);
                    System.out.println("Indices: " + i + " and " + j);
                    found = true;
                }
            }
        }

        // 6: If no pair exists
        if (!found) {
            System.out.println("No pair found that equals " + target);
        }

        input.close();
    }
}