import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {
        Scanner integers = new Scanner(System.in);

        System.out.print("Enter the number of elements the array should be: ");
        int width = integers.nextInt();

        int[] numbers = new int[width];

        System.out.println("For the  " + width + " integer(s), enter one at a time:");
        for (int i = 0; i <= width - 1; i++) {
            System.out.print("  Element at [" + i + "]: ");
            numbers[i] = integers.nextInt();
        }

        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i <= numbers.length - 1; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        System.out.println("\n Results: ");
        System.out.println("The maximum Value in the array is : " + maxValue);
        System.out.println("The value was found at Index: " + maxIndex);

        integers.close();
    }
}
