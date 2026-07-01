import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = input.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("\nPair found!");
                    System.out.println("Index " + i + " (" + arr[i] + ") + Index " + j + " (" + arr[j] + ") = " + target);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("\nNo pair exists with the given target sum.");
        }

        input.close();
    }
}