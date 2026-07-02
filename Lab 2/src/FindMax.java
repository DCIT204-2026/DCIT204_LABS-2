import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();

        int[] array = new int[size];

        System.out.println("Enter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            array[i] = input.nextInt();
        }

        int max = array[0];
        int maxIndex = 0;

        for (int i = 1; i < size; i++) {

            if (array[i] > max) {
                max = array[i];
                maxIndex = i;
            }

        }

        System.out.println("\n--- Result ---");
        System.out.println("Maximum value: " + max);
        System.out.println("Index: " + maxIndex);

        input.close();

    }

}