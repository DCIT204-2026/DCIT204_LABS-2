import java.util.Scanner;
public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();
        if (size < 2) {
            System.out.println("Array must have at least 2 elements to form a pair.");
            scanner.close();
            return;
        }
        int[] arr = new int[size];
        System.out.println("Enter " + size + " array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            arr[i] = scanner.nextInt();
        }
        System.out.print("Enter Target Sum: ");
        int target = scanner.nextInt();
        boolean found = false;
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("\n--- Pair Found ---");
                    System.out.println("Indices: " + i + ", " + j);
                    System.out.println("Values: " + arr[i] + ", " + arr[j]);
                    System.out.println("Equation: " + arr[i] + " + " + arr[j] + " = " + target);
                    found = true;
                    break;
                }
            }
            if (found) break;
        }
        if (!found) {
            System.out.println("\nNo pair of numbers sums to " + target);
        }
        scanner.close();
    }
}