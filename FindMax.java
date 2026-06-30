import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("========== FIND THE LARGEST NUMBER ==========");
        System.out.print("How many integers would you like to enter? ");

        int length = scan.nextInt();

        int[] values = new int[length];

        System.out.println("\nEnter your numbers:");

        for (int i = 0; i < length; i++) {
            System.out.print("Value " + (i + 1) + ": ");
            values[i] = scan.nextInt();
        }

        int largest = values[0];
        int position = 0;

        for (int i = 1; i < values.length; i++) {

            if (values[i] > largest) {
                largest = values[i];
                position = i;
            }

        }

        System.out.println("\n----------- RESULT -----------");
        System.out.println("Largest Number : " + largest);
        System.out.println("Found At Index : " + position);
        System.out.println("------------------------------");

        scan.close();
    }
}