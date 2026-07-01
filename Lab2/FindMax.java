import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array:");
        int size = input.nextInt();

        int[] numbers = new int[size];

        // Input array elements.
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            numbers[i] = input.nextInt();
        }
        // Finding max value and index.
        int max = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }
        //Output
        System.out.println("The maximum value is:" + max);
        System.out.println("It's index is:" + maxIndex);

        input.close();
    }
}