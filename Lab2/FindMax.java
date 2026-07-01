import java.util.Scanner;

// Lab 2 - FindMax
// Student: Issaka Sa-ad Timbilla | ID: 22410530

public class FindMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many elements? ");
        int n = input.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            System.out.print("  [" + i + "]: ");
            numbers[i] = input.nextInt();
        }

        // assume first element is the max, then check the rest
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        System.out.println("\nMax value: " + maxValue + " (at index " + maxIndex + ")");

        input.close();
    }
}
