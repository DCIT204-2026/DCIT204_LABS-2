import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();

        int[] array = new int[size];

        System.out.println("Enter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            array[i] = input.nextInt();
        }

        int max = array[0];
        int index = 0;

        for (int i = 1; i < size; i++) {
            if (array[i] > max) {
                max = array[i];
                index = i;
            }
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Maximum Value: " + max);
        System.out.println("Index: " + index);

        input.close();
    }
}