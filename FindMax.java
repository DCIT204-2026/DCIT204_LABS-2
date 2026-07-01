import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        int[] number = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.println("Enter element at index " + i + ": ");
            number[i] = scanner.nextInt();
        }

        int maxValue = number[0];
        int maxIndex = 0;

        for (int i = 1; i < size; i++) {
            if (number[i] > maxValue) {
                maxValue = number[i];
                maxIndex = i;
            }
        }

        System.out.println("\n--- Result ---");
        System.out.println("Maximum Value: " + maxValue);
        System.out.println("Found at Index: " + maxIndex);

        scanner.close();
    }

}