import java.util.Scanner;
public class FindMax {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.printf("Enter input element %d: ", i + 1);
            arr[i] = scanner.nextInt();
        }
        int max = arr[0];
        int index = 0;

        for (int i = 1; i <= arr.length - 1; i++) {
            if (arr[i] > max) {
                max = arr[i];
                index = i;
            }
        }
        System.out.println();
        System.out.println("Maximum value: " + max);
        System.out.println("Index of max value: " + index);

        scanner.close();
    }
}