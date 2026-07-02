import java.util.Scanner;
 
public class FindMax {
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        // Step 1: Get the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int n = input.nextInt();
 
        // Step 2: Create the array
        int[] numbers = new int[n];
 
        // Step 3: Fill the array with user input
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element at index " + i + ": ");
            numbers[i] = input.nextInt();
        }
 
        // Step 4: Search for the maximum value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;
 
        for (int i = 1; i < n; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }
 
        // Step 5: Display the results
        System.out.println("\n--- Results ---");
        System.out.println("Array: " + java.util.Arrays.toString(numbers));
        System.out.println("Maximum value: " + maxValue);
        System.out.println("Found at index: " + maxIndex);
 
        input.close();
    }
}