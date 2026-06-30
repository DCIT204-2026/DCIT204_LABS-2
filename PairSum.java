import java.util.Scanner;
public class PairSum {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.printf("Enter input element %d: ", i + 1);
            arr[i] = scanner.nextInt();
        }

        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        boolean found = false;

        for(int i = 0; i <= arr.length - 2; i++) {
            for(int j = i + 1; j < arr.length - 1; j++) {
                if(arr[i] + arr[j] == target) {

                    System.out.println();
                    System.out.println("Index 1: " + i);
                    System.out.println("Index 2: " + j);
                    System.out.println("Value at index " + i + " = " + arr[i]);
                    System.out.println("Value at index " + j + " = " + arr[j]);
                    System.out.println("Equation: " + arr[i] + " + " + arr[j] + " = " + target);

                    found = true;
                    break;
                }
            }
            if (found) break;
        }
        if (!found) {
            System.out.println("\nNo pair found with sum of " + target);
        }
        scanner.close();
    }
}