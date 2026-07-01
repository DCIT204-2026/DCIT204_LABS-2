import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Array size must be greater than 0.");
            return;
        }

        int[] array = new int[size];

        System.out.println("Enter the elements of the array one at a time:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        System.out.print("\nEnter the Target Sum: ");
        int targetSum = scanner.nextInt();

        boolean found = false;

        System.out.println("\nSearching for a pair...");
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (array[i] + array[j] == targetSum) {
                    System.out.println("Pair found!");
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Values: " + array[i] + " and " + array[j]);
                    System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + targetSum);
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("No pair found that adds up to the target sum.");
        }

        scanner.close();
    }
}
