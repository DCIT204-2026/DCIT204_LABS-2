import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		
		System.out.println("-----Interactive Find Maximum Algorithm-----");

        //Prompt the user for the number of elements in
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        //Create an integer array of that size
        int[] numbers = new int[size];

        //Prompt the user to enter each array element one at a time
        System.out.println("Enter the " + size + " elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Index " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        //Search through the array to find the max value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < size; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        //Display the results in a clear format
        System.out.println("\n--------------------------------------------");
        System.out.println("              Search Results               ");
        System.out.println("--------------------------------------------");
        System.out.println("Maximum Value Found : " + maxValue);
        System.out.println("Occurs at Index     : " + maxIndex);
        System.out.println("--------------------------------------------");

        scanner.close();
    }
}