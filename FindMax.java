import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("TASK 1: INTERACTIVE FIND MAXIMUM");
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("[-] Error: Array size must be greater than 0.");
            scanner.close();
            return; 
        }
        int[] array = new int[size];

        System.out.println("\nEnter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        //Assume the first item is the max
        int maxValue = array[0];
        int maxIndex = 0;

        //Start the scan from index 1 since index 0 is already maxValue
        for (int i = 1; i < size; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i]; 
                maxIndex = i;        
            }
        }

        // Step 6: Output formatting
        System.out.println("\n-----------------------------------------");
        System.out.println("[+] Search Complete!");
        System.out.println("Maximum Value : " + maxValue);
        System.out.println("Found at Index: " + maxIndex);
        scanner.close(); // Clean up resource leak
    }
}