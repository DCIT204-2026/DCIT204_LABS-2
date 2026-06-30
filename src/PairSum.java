import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        int[] array = new int[size];


        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            array[i] = scanner.nextInt();
        }


        System.out.print("\nEnter the target sum: ");
        int target = scanner.nextInt();


        boolean found = false;

        for (int i = 0; i < size; i++) {

            for (int j = i + 1; j < size; j++) {

                if (array[i] + array[j] == target) {

                    System.out.println("\n----------- RESULT -----------");
                    System.out.println("Pair found!");
                    System.out.println("Index 1: " + i + " Value: " + array[i]);
                    System.out.println("Index 2: " + j + " Value: " + array[j]);
                    System.out.println("Equation: "
                            + array[i] + " + " + array[j]
                            + " = " + target);
                    System.out.println("------------------------------");

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }



        if (!found) {
            System.out.println("\nNo pair exists that adds up to " + target);
        }


        scanner.close();
    }
}

