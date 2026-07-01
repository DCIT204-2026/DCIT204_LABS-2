import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompt for the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // 2. Create the integer array of that size
        int[] numbers = new int[size];

        // 3. Prompt the user to enter each element one at a time
        System.out.println("Please enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // 4. Search through the array to determine max value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // 5. Display the results in a clear and professional format
        System.out.println("\n----------------------------------");
        System.out.println("        ALGORITHM RESULTS         ");
        System.out.println("----------------------------------");
        System.out.printf("Maximum Value Found : %d\n", maxValue);
        System.out.printf("Occurs at Index     : %d\n", maxIndex);
        System.out.println("----------------------------------");

        // Close the scanner resource
        scanner.close();
    }
}