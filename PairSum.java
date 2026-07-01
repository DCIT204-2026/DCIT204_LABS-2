import java.util.Scanner;

public class PairSum {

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

        System.out.print("Enter the target sum: ");
        int target = input.nextInt();

        boolean found = false;

        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {

                if (array[i] + array[j] == target) {

                    System.out.println("\n===== PAIR FOUND =====");
                    System.out.println("Index 1: " + i);
                    System.out.println("Index 2: " + j);
                    System.out.println("Value 1: " + array[i]);
                    System.out.println("Value 2: " + array[j]);
                    System.out.println(array[i] + " + " + array[j] + " = " + target);

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("\nNo pair found with the target sum.");
        }

        input.close();
    }
}