import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Array size must be greater than 0.");
            return;
        }

        int[] array = new int[size];

        System.out.println("Enter the elements of the array one at a time:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        int max = array[0];
        int maxIndex = 0;

        for (int i = 1; i < size; i++) {
            if (array[i] > max) {
                max = array[i];
                maxIndex = i;
            }
        }

        System.out.println("\nResults:");
        System.out.println("Maximum Value: " + max);
        System.out.println("Index of Maximum Value: " + maxIndex);
        
        scanner.close();
    }
}
