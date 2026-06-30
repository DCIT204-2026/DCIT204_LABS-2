import java.util.Scanner;

public class PairSum {

    public static int[] pairSum(int[] arr, int target) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }

        return null;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //prompting user for size of array
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // 2. Accept array elements
        int[] arr = new int[n];

        System.out.println("\nEnter array elements:");

        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        // 3. Prompt for target
        System.out.print("\nEnter target sum: ");
        int target = sc.nextInt();

        // 4. Brute Force Pair Sum
        int[] result = pairSum(arr, target);

        // 5. Display results
        if (result != null) {

            int i = result[0];
            int j = result[1];

            System.out.println("Index 1 : " + i);
            System.out.println("Index 2 : " + j);
            System.out.println("Value 1 : " + arr[i]);
            System.out.println("Value 2 : " + arr[j]);
            System.out.println("Equation: " + arr[i] + " + " + arr[j] + " = " + target);

        } else {

            System.out.println("\nNo pair exists whose sum equals " + target);

        }

        sc.close();
    }
}