import java.util.InputMismatchException;
import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt  User for array size 
        int size = readPositiveInt(input, "Enter the number of elements in the array: ");

        // Create the array
        int[] numbers = new int[size];

        // Accept array elements 
        System.out.println("\nEnter the array elements:");
        for (int i = 0; i < size; i++) {
            numbers[i] = readInt(input, "Element " + (i + 1) + ": ");
        }

        // Prompt for target sum 
        int target = readInt(input, "\nEnter the Target Sum: ");

        boolean found = false;

        // Brute Force (Nested Loop) search
        for (int i = 0; i < size - 1 && !found; i++) {
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\n PAIR FOUND ");
                    System.out.println("Index of First Element : " + i);
                    System.out.println("Value of First Element : " + numbers[i]);
                    System.out.println("Index of Second Element : " + j);
                    System.out.println("Value of Second Element : " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    found = true;
                    break;
                }
            }
        }

        // If no pair exists
        if (!found) {
            System.out.println("\nNo pair of numbers found whose sum equals " + target + ".");
        }

        input.close();
    }

    // Keeps prompting until a positive integer is entered
    private static int readPositiveInt(Scanner input, String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = input.nextInt();
                if (value > 1) { // need at least 2 elements for a pair
                    break;
                }
                System.out.println("Please enter a number greater than 1 (need at least 2 elements).");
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