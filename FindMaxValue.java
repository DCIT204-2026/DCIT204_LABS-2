import java.util.Scanner;

public class FindMaxValue {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Prompt for number of elements
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Validate size
        while (size <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
            size = scanner.nextInt();
        }

        // Step 2: Create the array
        int[] numbers = new int[size];

        // Step 3: Prompt for each element
        System.out.println("\nEnter " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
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

        // Step 5: Display results
        System.out.println("\n===== Array Summary =====");
        System.out.print("Array contents: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        System.out.println("--------------------------");
        System.out.println("Maximum value : " + maxValue);
        System.out.println("Found at index: " + maxIndex);
        System.out.println("==========================");

        scanner.close();
    }
}
