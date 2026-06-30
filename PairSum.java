import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many elements do you want in the array? ");
        int size = scanner.nextInt();

        int[] array = new int[size];

        System.out.println("Enter the " + size + " elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        System.out.print("\nEnter the target sum: ");
        int target = scanner.nextInt();

        boolean found = false;

        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    System.out.println("\nPair found!");
                    System.out.println("Index " + i + " and Index " + j);
                    System.out.println("Values: " + array[i] + " and " + array[j]);
                    System.out.println(array[i] + " + " + array[j] + " = " + target);
                    found = true;
                    break;
                }
            }
            if (found)
                break;
        }

        if (!found) {
            System.out.println("\nNo pair in the array adds up to " + target + ".");
        }

        scanner.close();
    }
}