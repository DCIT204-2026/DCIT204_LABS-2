import java.util.Scanner;

public class FindMaximum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements:");
        int size = input.nextInt();
        int[] numbers = new int[size];

        System.out.println("Enter the elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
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
        System.out.println("The maximum value is " + maxValue + " at index " + maxIndex);
        input.close();
    }
}