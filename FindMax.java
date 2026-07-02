import java.util.Scanner;

/**
 * Task 1: Interactive Find Maximum Algorithm
 * This program prompts the user to enter the size and elements of an array,
 * then searches for the maximum value and the index where it first occurs.
 * 
 * Time Complexity: O(n) - where n is the size of the array.
 * Space Complexity: O(1) auxiliary space.
 */
public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("==================================================");
        System.out.println("       Interactive Find Maximum Algorithm        ");
        System.out.println("==================================================");
        
        // Step 1: Prompt the user for the number of elements
        int size = 0;
        while (true) {
            System.out.print("Enter the number of elements in the array (must be > 0): ");
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                if (size > 0) {
                    break;
                } else {
                    System.out.println("Error: Size must be a positive integer greater than 0.");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter a valid integer.");
                scanner.next(); // clear invalid token
            }
        }
        
        // Step 2: Create the array of the given size
        int[] array = new int[size];
        
        // Step 3: Prompt user for each array element
        System.out.println("\nEnter " + size + " integer elements:");
        for (int i = 0; i < size; i++) {
            while (true) {
                System.out.print("Element " + i + " (at index " + i + "): ");
                if (scanner.hasNextInt()) {
                    array[i] = scanner.nextInt();
                    break;
                } else {
                    System.out.println("Error: Invalid input. Please enter an integer.");
                    scanner.next(); // clear invalid token
                }
            }
        }
        
        // Step 4: Search the array for the maximum value and its index
        int maxVal = array[0];
        int maxIndex = 0;
        for (int i = 1; i < size; i++) {
            if (array[i] > maxVal) {
                maxVal = array[i];
                maxIndex = i;
            }
        }
        
        // Step 5: Display results in a clear and professional format
        System.out.println("\n=================== Results ======================");
        System.out.print("Array elements: [");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        System.out.println("Maximum Value: " + maxVal);
        System.out.println("Index of Maximum Value: " + maxIndex);
        System.out.println("--------------------------------------------------");
        System.out.println("Complexity Analysis:");
        System.out.println("- Time Complexity: O(n) - We loop through the array of size n exactly once.");
        System.out.println("- Space Complexity: O(1) - We only use a few variables for tracking.");
        System.out.println("==================================================");
        
        scanner.close();
    }
}
