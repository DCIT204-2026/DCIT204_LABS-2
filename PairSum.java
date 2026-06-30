import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==== PAIR SUM SEARCH ====");

        System.out.print("Enter number of elements: ");
        int size = input.nextInt();

        int[] numbers = new int[size];

        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i  + ": ");
            numbers[i] = input.nextInt();
        }

        System.out.print("\nEnter Target Sum: ");
        int target = input.nextInt();

        boolean found = false;

        for (int i = 0; i < size; i++) {

            for (int j = i + 1; j < size; j++) {

                if (numbers[i] + numbers[j] == target) {

                    System.out.println("\n========== RESULT ==========");
                    System.out.println("Pair Found!");
                    System.out.println("Index 1 : " + i);
                    System.out.println("Index 2 : " + j);
                    System.out.println("Values  : " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);

                    found = true;
                    break;
                }

            }

            if (found) {
                break;
            }

        }

        if (!found) {

            System.out.println("\n========== RESULT ==========");
            System.out.println("No pair found with target sum " + target);

        }

        input.close();
    }
}
