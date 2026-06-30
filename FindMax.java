import java.util.InputMismatchException;
import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Prompt User for the number of elements 
        int size = readPositiveInt(input, "Enter the number of elements in the array: ");

        // Create the array
        int[] numbers = new int[size];

        // Read array elements 
        System.out.println("\nEnter the array elements:");
        for (int i = 0; i < size; i++) {
            numbers[i] = readInt(input, "Element " + (i + 1) + ": ");
        }

        // Assume the first element is the maximum
        int max = numbers[0];
        int maxIndex = 0;

        // Search for the maximum value and its index
        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }

        // Display the results
        System.out.println("\n RESULTS ");
        System.out.print("Array Elements : ");
        for (int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();
        System.out.println("Maximum Value   : " + max);
        System.out.println("Found at Position: "+ "index3 " + maxIndex);

        input.close();
    }

    // Keeps prompting until a positive integer is entered
    private static int readPositiveInt(Scanner input, String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = input.nextInt();
                if (value > 0) {
                    break;
                }
                System.out.println("Please enter a number greater than 0.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                input.next(); 
            }
        }
        return value;
    }

    // Keeps prompting until a valid integer is entered
    private static int readInt(Scanner input, String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = input.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                input.next(); 
            }
        }
        return value;
    }
}