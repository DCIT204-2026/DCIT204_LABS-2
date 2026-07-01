import java.util.Scanner;

public class TargetSumPair {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = input.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter array elements: ");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            arr[i] = input.nextInt();
        }
        System.out.print("Enter target sum: ");
        int targetSum = input.nextInt();
        boolean found = false;
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (arr[i] + arr[j] == targetSum) {
                    System.out.println("Pair found: (" + arr[i] + ", " + arr[j] + ")");
                    System.out.println("Pair found:");
                    System.out
                            .println("Index " + i + "(value " + arr[i] + ") and Index " + j + "(value " + arr[j] + ")");
                    System.out.println("Equation: " + arr[i] + " + " + arr[j] + " = " + targetSum);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No pair found with the given target sum.");
        }
        input.close();
    }
}