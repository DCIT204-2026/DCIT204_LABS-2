import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("========== PAIR SUM SEARCH ==========");

        System.out.print("Enter the number of values: ");
        int length = scan.nextInt();

        int[] values = new int[length];

        System.out.println("\nEnter the values:");

        for (int i = 0; i < length; i++) {
            System.out.print("Value " + (i + 1) + ": ");
            values[i] = scan.nextInt();
        }

        System.out.print("\nEnter the target sum: ");
        int target = scan.nextInt();

        boolean pairFound = false;

        for (int first = 0; first < length - 1; first++) {

            for (int second = first + 1; second < length; second++) {

                if (values[first] + values[second] == target) {

                    System.out.println("\n******** PAIR FOUND ********");
                    System.out.println("First Index  : " + first);
                    System.out.println("Second Index : " + second);
                    System.out.println("Values       : " + values[first] + " and " + values[second]);
                    System.out.println("Verification : " + values[first] + " + " + values[second] + " = " + target);
                    System.out.println("****************************");

                    pairFound = true;
                    break;
                }

            }

            if (pairFound) {
                break;
            }

        }

        if (!pairFound) {
            System.out.println("\nNo two values in the array add up to " + target + ".");
        }

        scan.close();
    }
}