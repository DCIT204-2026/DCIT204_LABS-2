
import java.util.Scanner;

public class PairSum {

    public static int[] findPair(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            arr[i] = sc.nextInt();
        }

        if (arr == null || arr.length == 0) {
            System.out.println("Empty Array");
        } else {
            System.out.print("Enter target sum: ");
            int target = sc.nextInt();

            int[] result = findPair(arr, target);

            if (result != null) {
                int i = result[0];
                int j = result[1];
                System.out.println("\nRESULT");
                System.out.println("Pair found at indices " + i + " and " + j);
                System.out.println("Values: " + arr[i] + " + " + arr[j] + " = " + target);
            } else {
                System.out.println("\nRESULT");
                System.out.println("No matching pair found.");
            }
        }

        sc.close();
    }
}
