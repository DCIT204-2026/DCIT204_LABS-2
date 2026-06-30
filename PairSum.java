import java.util.Scanner;

public class PairSum {

    public static int[] findPair(int[] a, int target) {
        int comparisons = 0;
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = i + 1; j < a.length; j++) {
                comparisons++;
                if (a[i] + a[j] == target) {
                    System.out.println("comparisons = " + comparisons);
                    return new int[]{i, j};
                }
            }
        }
        System.out.println("comparisons = " + comparisons);
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();

        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + i + ": ");
            array[i] = sc.nextInt();
        }

        System.out.print("Enter the target sum: ");
        int target = sc.nextInt();

        int[] result = findPair(array, target);

        if (result[0] == -1) {
            System.out.println("\nNo pair found that sums to " + target + ".");
        } else {
            int i = result[0];
            int j = result[1];
            System.out.println("Pair found at indexes " + i + " and " + j);
            System.out.println("Values: " + array[i] + " and " + array[j]);
            System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + target);
        }

        sc.close();
    }
}