import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }

        
        System.out.print("Enter the target sum: ");
        int targetSum = scanner.nextInt();

        boolean found = false;
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == targetSum) {
                    System.out.println("Pair found: (" + arr[i] + ", " + arr[j] + ") at indices " + i + " and " + j);
                    found = true;
                    scanner.close();
                }
            }
        }

        if (!found) {
            System.out.println("No pair found that adds up to " + targetSum);
        }
        scanner.close();
    }
}
