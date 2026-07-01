import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Prompt for the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        while (n <= 0) {
            System.out.print("Array size must be positive. Enter again: ");
            n = scanner.nextInt();
        }

        // Step 2: Create the array
        int[] numbers = new int[n];

        // Step 3: Collect array elements from the user
        System.out.println("\nEnter " + n + " integer value(s):");
        for (int i = 0; i < n; i++) {
            System.out.print("  Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 4: Search for the maximum value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // Step 5: Display the results
        System.out.println("\n===== RESULT =====");
        System.out.println("Array Entered   : " + java.util.Arrays.toString(numbers));
        System.out.println("Maximum Value   : " + maxValue);
        System.out.println("Found at Index  : " + maxIndex);
        System.out.println("===================");

        scanner.close();
    }
}
