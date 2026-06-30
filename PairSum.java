import java.util.Scanner;


public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Asks the user to enter the size and the elements of the array
        System.out.print("Enter the number of elements in an array: ");
        int n = scanner.nextInt();

        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        // Asks the user for the target sum to search for
        System.out.print("Enter target element: ");
        int target = scanner.nextInt();

        int[] result = pairSum(array, target);

        // if no pair is found then print the message no pair found, if not then go ahead and display the pair
        if (result[0] == -1) {
            System.out.println("No pair found that sums to " + target);
        } else {
            System.out.println();
            System.out.println("Pair found at index " + result[0] + " and "+ result[1]);
            System.out.println("Values: " + array[result[0]] + " and " +array[result[1]]);
            System.out.println("Equation: " + array[result[0]] + " + " + array[result[1]] + " = " + target);
        }
    }

    public static int[] pairSum(int[] array, int target) {
        int n = array.length;

        // Loops through every pair of elements in the array
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // if two elements add up to the target then return their indices
                if (array[i] + array[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        // return -1, -1 if no pair was found
        return new int[]{-1, -1};
    }
}