import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        while (n <= 0) {
            System.out.print("Array size must be positive. Please enter again: ");
            n = scanner.nextInt();
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integer values:");
        for (int i = 0; i < n; i++) {
            System.out.print("  Element[" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        boolean found = false;
        int firstIndex = -1;
        int secondIndex = -1;

        for (int i = 0; i < n && !found; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break;
                }
            }
        }

        if (found) {
            System.out.println("Pair Found!");
            System.out.println("Index 1        : " + firstIndex + " (Value: " + arr[firstIndex] + ")");
            System.out.println("Index 2        : " + secondIndex + " (Value: " + arr[secondIndex] + ")");
            System.out.println("Equation       : " + arr[firstIndex] + " + " + arr[secondIndex] + " = " + target);
        } else {
            System.out.println("No pair found that sums to " + target + ".");
        }

        scanner.close();
    }
}