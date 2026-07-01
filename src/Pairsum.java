import java.util.Scanner;

public class Pairsum {

    public static int[] pairSum(int[] arr, int target) {
        for (int i = 0; i <= arr.length - 2; i++) {
            for (int j = i + 1; j <= arr.length - 1; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{arr[i], arr[j], i, j};
                }
            }
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = scanner.nextInt();

        int[] result = pairSum(arr, target);

        if (result.length == 0) {
            System.out.println("No pair found.");
        } else {
            System.out.println("Pair Found: " + result[0] + " + " + result[1] + " = " + target);
            System.out.println("Indices: " + result[2] + ", " + result[3]);
        }

        scanner.close();
    }
}
