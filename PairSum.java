import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();
        
        int[] array = new int[size];
        
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            array[i] = scanner.nextInt();
        }
        
        System.out.print("Enter target sum: ");
        int target = scanner.nextInt();
        
        boolean pairFound = false;
        
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    System.out.println("Pair found:");
                    System.out.println("Index " + i + " + Index " + j);
                    System.out.println(array[i] + " + " + array[j] + " = " + target);
                    pairFound = true;
                }
            }
        }
        
        if (!pairFound) {
            System.out.println("No pair found with sum " + target);
        }
        
        scanner.close();
    }
}

