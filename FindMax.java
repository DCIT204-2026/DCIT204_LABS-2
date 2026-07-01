import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Array size must be greater than zero.");
            input.close();
            return;
        }

        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element at index " + i + ": ");
            numbers[i] = input.nextInt();
        }

        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < size; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        System.out.println();
        System.out.println("===== Maximum Value Result =====");
        System.out.println("Maximum Value: " + maxValue);
        System.out.println("Index: " + maxIndex);

        input.close();
    }
}