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
        System.out.println("Enter " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }


        System.out.print("\nEnter the Target Sum: ");
        int target = scanner.nextInt();

  
        boolean found = false;

        System.out.println("\n----- Results -----");

        for (int i = 0; i < numbers.length && !found; i++) {
            for (int j = i + 1; j < numbers.length && !found; j++) {
                if (numbers[i] + numbers[j] == target) {
                    found = true;

                    
                    System.out.println("Pair found!");
                    System.out.println("Indices: [" + i + "] and [" + j + "]");
                    System.out.println("Values: " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                }
            }
        }

      
        if (!found) {
            System.out.println("No pair was found that adds up to " + target + ".");
        }

        System.out.println("--------------------");

        scanner.close();
    }
}