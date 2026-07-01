import java.util.Scanner;

public class PairSum{

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter the number of elements in the array: ");
            int size = scanner.nextInt();

            while (size <= 0) {
                System.out.print("Array size must be greater than 0. Please enter again: ");
                size = scanner.nextInt();
            }

            int[] numbers = new int[size];

            System.out.println("\nEnter " + size + " integer value(s):");
            for (int i = 0; i < size; i++) {
                System.out.print("Element [" + i + "]: ");
                numbers[i] = scanner.nextInt();
            }

            System.out.print("Enter the Target Sum: ");
            int target = scanner.nextInt();


            boolean found = false;

            outerLoop:
            for (int i = 0; i < numbers.length; i++) {
                for (int j = i + 1; j < numbers.length; j++) {
                    if (numbers[i] + numbers[j] == target) {
                        found = true;
                        System.out.println("           PAIR FOUND!             ");
                        System.out.println("Index 1             : " + i);
                        System.out.println("Index 2             : " + j);
                        System.out.println("Value 1             : " + numbers[i]);
                        System.out.println("Value 2             : " + numbers[j]);
                        System.out.println("Equation            : " + numbers[i] + " + " + numbers[j] + " = " + target);
                        break outerLoop;
                    }
                }
            }
            if (!found) {
                System.out.println("No pair of numbers in the array adds up to " + target + ".");
            }

            scanner.close();
        }
}
