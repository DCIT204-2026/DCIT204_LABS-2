import java.util.Scanner;
import java.util.Arrays;

public class FindMax {

    public static int findMax(int[] arr) {

        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int findMaxIndex(int[] arr) {
        int max = arr[0];
        int index = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                index = i;
            }
        }
        return index;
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
        if (arr.length == 0 || arr == null) {
            System.out.println("Empty Array");
        } else {
            System.out.println("\nRESULT");
            System.out.println("Array: " + Arrays.toString(arr));
            System.out.println("Maximum Value of Array: " + findMax(arr));
            System.out.println("Index of Maximum Value: " + findMaxIndex(arr));
        }
        sc.close();
    }
}
