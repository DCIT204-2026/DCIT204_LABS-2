import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        if (size <= 1) {
            System.out.println("Array size must be at least 2 to find a pair.");
            scanner.close();
            return;
        }

        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            values[i] = scanner.nextInt();
        }

        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        boolean found = false;
        int indexA = -1;
        int indexB = -1;

        for (int i = 0; i < values.length - 1 && !found; i++) {
            for (int j = i + 1; j < values.length; j++) {
                if (values[i] + values[j] == target) {
                    found = true;
                    indexA = i;
                    indexB = j;
                    break;
                }
            }
        }

        System.out.println();
        if (found) {
            System.out.println("=== Pair Sum Result ===");
            System.out.println("Pair found at indices " + indexA + " and " + indexB + ".");
            System.out.println("Values: " + values[indexA] + " and " + values[indexB] + ".");
            System.out.println("Equation: " + values[indexA] + " + " + values[indexB] + " = " + target);
        } else {
            System.out.println("No unique pair of values in the array sums to " + target + ".");
        }

        scanner.close();
    }
}
