import java.util.Scanner;
public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();
        if (size <= 0) {
            System.out.println("Array size must be greater than 0.");
            scanner.close();
            return;
        }
        int[] arr = new int[size];
        System.out.println("Enter " + size + " array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            arr[i] = scanner.nextInt();
        }
        int maxValue = arr[0];
        int maxIndex = 0;
        for (int i = 1; i < size; i++) {
            if (arr[i] > maxValue) {
                maxValue = arr[i];
                maxIndex = i;
            }
        }
        System.out.println("\n--- Results ---");
        System.out.println("Maximum Value: " + maxValue);
        System.out.println("Index of Maximum Value: " + maxIndex);
        scanner.close();
    }
}