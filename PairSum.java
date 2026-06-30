import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        
        int[] numbers = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        
        boolean found = false;
        int index1 = -1, index2 = -1;

        for (int i = 0; i < n && !found; i++) {
            for (int j = i + 1; j < n; j++) {
                if (numbers[i] + numbers[j] == target) {
                    index1 = i;
                    index2 = j;
                    found = true;
                    break;
                }
            }
        }

       
        System.out.println("\n Results ");
        if (found) {
            System.out.println("Pair found!");
            System.out.println("Index 1: " + index1 + " (Value: " + numbers[index1] + ")");
            System.out.println("Index 2: " + index2 + " (Value: " + numbers[index2] + ")");
            System.out.println("Equation: " + numbers[index1] + " + " + numbers[index2] + " = " + target);
        } else {
            System.out.println("No pair found that adds up to " + target + ".");
        }


        scanner.close();
    }
}