import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        if (size <= 1) {
            System.out.println("Array size must be at least 2 to find a pair.");
            scanner.close();
            return;
        }

        int[] numbers = new int[size];
        System.out.println("Enter the " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i+1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Enter the target sum: ");
        int targetSum = scanner.nextInt();

        boolean pairFound = false;
        int firstIndex = -1;
        int secondIndex = -1;

        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    firstIndex = i;
                    secondIndex = j;
                    pairFound = true;
                    break;
                }
            }
            if (pairFound) {
                break;
            }
        }

        System.out.println();
        if (pairFound) {
            System.out.println("Pair Sum Result");
            System.out.println("First index: " + firstIndex);
            System.out.println("Second index: " + secondIndex);
            System.out.println(numbers[firstIndex] + " + " + numbers[secondIndex] + " = " + targetSum);
        } else {
            System.out.println("No pair of values in the array adds up to " + targetSum + ".");
        }

        scanner.close();
    }
}

