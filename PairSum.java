
import java.util.Scanner;

class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the size of your array: ");
        int arraySize = scanner.nextInt();
        System.out.println();

        int arr[] = new int[arraySize];
        for (int i = 0; i < arraySize; i++) {
            System.out.print("Enter element " + (i + 1) + " :  ");
            arr[i] = scanner.nextInt();
        }
        System.out.println();
        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        int value_1;
        int value_2;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];
                if (sum == target) {
                    value_1 = arr[i];
                    value_2 = arr[j];
                    System.out.println("The two values that add up to " + target + " are " + value_1 + " and " + value_2);
                    found = true;
                }
            }
        }
        System.out.println();
        if (!found) {
            System.out.println("No two values add up to " + target);
        }

    }
}
