import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        while (size <= 1) {
            System.out.print("Array size must be at least 2. Please enter again: ");
            size = scanner.nextInt();
        }

        int[] numbers = new int[size];
        System.out.println("\nEnter " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("\nEnter the Target Sum: ");
        int target = scanner.nextInt();

        boolean found = false;
        int firstIndex = -1;
        int secondIndex = -1;

        for (int i = 0; i < numbers.length && !found; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    found = true;
                    break;
                }
            }
        }

        System.out.println("\n----- Results -----");
        if (found) {
            int a = numbers[firstIndex];
            int b = numbers[secondIndex];
            System.out.println("Pair Found!");
            System.out.println("Indices : " + firstIndex + " and " + secondIndex);
            System.out.println("Values  : " + a + " and " + b);
            System.out.println("Equation: " + a + " + " + b + " = " + target);
        } else {
            System.out.println("No pair was found that sums to " + target + ".");
        }
        System.out.println("--------------------");

        scanner.close();
    }
}