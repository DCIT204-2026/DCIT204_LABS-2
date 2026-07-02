import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();


        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }


        int max = numbers[0];
        int maxIndex = 0;


        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }

        // Display the result
        System.out.println("\n===== Results =====");
        System.out.println("Maximum value: " + max);
        System.out.println("Index of maximum value: " + maxIndex);

        input.close();
    }
}