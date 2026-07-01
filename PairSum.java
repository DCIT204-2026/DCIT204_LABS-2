import java.util.Scanner;

public class PairSum {

    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Prompt for the array size
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        while (n <= 0) {
            System.out.print("Array size must be positive. Please enter again: ");
            n = scanner.nextInt();
        }

        // Step 2: Accept each array element
        int[] arr = new int[n];
        System.out.println("Enter " + n + " integer values:");
        for (int i = 0; i < n; i++) {
            System.out.print("  Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        // Step 3: Prompt for the target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 4: Brute Force (Nested Loop) search for a matching pair
        boolean found = false;
        int firstIndex = -1, secondIndex = -1;

        for (int i = 0; i < arr.length && !found; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break;
                }
            }
        }

        // Step 5 / 6: Display the results
        System.out.println("\n==================================");
        System.out.println("           RESULTS SUMMARY         ");
        System.out.println("==================================");

        if (found) {
            int a = arr[firstIndex];
            int b = arr[secondIndex];
            System.out.println("Pair Found!");
            System.out.println("Index   |   Value");
            System.out.println("    "+firstIndex+"   |   "+a );
            System.out.println("    "+secondIndex+"   |   "+b );
            System.out.println("Equation : " + a + " + " + b + " = " + target);
        } else {
            System.out.println("No pair of elements in the array sums to " + target + ".");
        }
        System.out.println("==================================");

        scanner.close();
    }
}