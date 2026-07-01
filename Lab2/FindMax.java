import java.util.Scanner;

public class FindMax {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter the number of elements in the array: ");
            int size = scanner.nextInt();

            while (size <= 0) {
                System.out.print("Array size must be greater than 0. Please enter again: ");
                size = scanner.nextInt();
            }

            int[] numbers = new int[size];


            System.out.println("Enter " + size + " integer value(s):");
            for (int i = 0; i < size; i++) {
                System.out.print("Element [" + i + "]: ");
                numbers[i] = scanner.nextInt();
            }

            int maxValue = numbers[0];
            int maxIndex = 0;

            for (int i = 1; i < numbers.length; i++) {
                if (numbers[i] > maxValue) {
                    maxValue = numbers[i];
                    maxIndex = i;
                }
            }
            System.out.println("           RESULTS SUMMARY         ");
            System.out.print("Array Entered      : [");
            for (int i = 0; i < numbers.length; i++) {
                System.out.print(numbers[i]);
                if (i < numbers.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
            System.out.println("Maximum Value       : " + maxValue);
            System.out.println("Found at Index      : " + maxIndex);

            scanner.close();
        }
     }
