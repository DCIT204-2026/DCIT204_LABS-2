import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        while (n <= 1) {
            System.out.print("Array size must be at least 2. Please enter again: ");
            n = scanner.nextInt();
        }


        int[] arr = new int[n];

        // Step 3: Collect array elements from the user
        System.out.println("Enter " + n + " integer values:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }


        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();


        boolean found = false;

        for (int i = 0; i < arr.length && !found; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Pair Found!");
                    System.out.println("Indices : (" + i + ", " + j + ")");
                    System.out.println("Values  : (" + arr[i] + ", " + arr[j] + ")");
                    System.out.println("Equation: " + arr[i] + " + " + arr[j] + " = " + target);
                    found = true;
                    break;
                }
            }
        }

        // Step 6: No pair found
        if (!found) {
            System.out.println("No pair of elements in the array sums to " + target + ".");
        }

        scanner.close();
    }
}
