import java.util.Scanner;

public class FindMax {

    public static int[] findMaximum(int[] arr) {

        int max = arr[0];
        int index = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                index = i;
            }
        }

        return new int[]{max, index};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //reading user array size
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        //create array
        int[] arr = new int[n];

        // Read array elements
        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        // Find maximum
        int[] result = findMaximum(arr);

        System.out.println("Maximum Value : " + result[0]);
        System.out.println("Maximum Index : " + result[1]);

        sc.close();
    }
}