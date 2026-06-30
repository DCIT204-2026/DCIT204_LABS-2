import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Ask user for array size
        System.out.print("Enter number of elements: ");
        int size = input.nextInt();

        // Step 2: Create array
        int[] array = new int[size];

        // Step 3: Collect elements
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = input.nextInt();
        }

        // Step 4: Find maximum value
        int maxValue = array[0];
        int maxIndex = 0;

        for (int i = 1; i < size; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i];
                maxIndex = i;
            }
        }

        // Step 5: Display results
        System.out.println("\nMaximum Value: " + maxValue);
        System.out.println("Found at Index: " + maxIndex);
    }
}
