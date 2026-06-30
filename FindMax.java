import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            System.out.print("Enter the number of elements in the array: ");
            int n = input.nextInt();

            int[] numbers = new int[n];

            System.out.println("\nEnter the array elements:");

            for (int i = 0; i < n; i++) {
                System.out.print("Element " + i + ": ");
                numbers[i] = input.nextInt();
            }

            int maxValue = numbers[0];
            int maxIndex = 0;

            for (int i = 1; i < n; i++) {
                if (numbers[i] > maxValue) {
                    maxValue = numbers[i];
                    maxIndex = i;
                }
            }

            System.out.println("\nRESULT FOUND");
            System.out.println("Maximum Value : " + maxValue);
            System.out.println("Index Position: " + maxIndex);
        }
    }
}