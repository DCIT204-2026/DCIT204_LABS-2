import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("How many elements in the array? ");
        int n = input.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = input.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                if (arr[i] + arr[j] == target) {
                    System.out.println("Pair found!");
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Values: " + arr[i] + " and " + arr[j]);
                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("No pair found.");
        }

        input.close();
    }
}