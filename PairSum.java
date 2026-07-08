import java.util.Scanner;


 
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        int[] array = new int[size];
        System.out.println("Enter " + size + " integer(s), one per line:");
        for (int i = 0; i < size; i++) {
            System.out.print("  Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

     
        System.out.print("\nEnter the Target Sum: ");
        int target = scanner.nextInt();

        boolean found = false;

        outer:
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    System.out.println("\n--- Pair Found ---");
                    System.out.println("Index  : [" + i + "] and [" + j + "]");
                    System.out.println("Values : " + array[i] + " and " + array[j]);
                    System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + target);
                    found = true;
                    break outer;
                }
            }
        }

        if (!found) {
            System.out.println("\nNo pair found that adds up to " + target + ".");
        }

        scanner.close();
    }
}
