import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = scanner.nextInt();


        for (int i = 0; i < size - 1; i++) {

            for (int j = i + 1; j < size; j++) {

                if (numbers[i] + numbers[j] == target) {

                    System.out.println("Pair found:");
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Values: "
                            + numbers[i] + " and " + numbers[j]);
                    System.out.println(numbers[i] + " + "
                            + numbers[j] + " = " + target);

                    scanner.close();
                    return;
                }
            }
        }

        System.out.println("No pair found.");

        scanner.close();
    }
}