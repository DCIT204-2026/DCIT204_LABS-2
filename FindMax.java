import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Getting array size
        System.out.print("Enter the number of elements in the array: ");
        int size = input.nextInt();

        int[] array = new int[size];

        // Getting array elements
        System.out.println("Enter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            array[i] = input.nextInt();
        }


        // Assuming the first element is maximum
        int max = array[0];
        int maxIndex = 0;


        // Searching for the maximum value
        for (int i = 1; i < size; i++) {

            if (array[i] > max) {
                max = array[i];
                maxIndex = i;
            }

        }


        // Displaying result
        System.out.println("\n===== Result =====");
        System.out.println("Maximum value: " + max);
        System.out.println("Index of maximum value: " + maxIndex);


        input.close();
    }
}