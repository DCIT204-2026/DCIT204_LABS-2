import java.util.Scanner;

public class PairSum {


    public static void findPairSum(int[] numbers, int target) {

        boolean found = false;


        for (int i = 0; i < numbers.length - 1; i++) {

            for (int j = i + 1; j < numbers.length; j++) {

                if (numbers[i] + numbers[j] == target) {

                    System.out.println("\n===== RESULTS =====");
                    System.out.println("Pair Found!");
                    System.out.println("Index 1: " + i);
                    System.out.println("Index 2: " + j);
                    System.out.println("Values: " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);

                    found = true;
                    return;
                }
            }
        }

        if (!found) {
            System.out.println("\n===== RESULTS =====");
            System.out.println("No pair found whose sum equals " + target + ".");
        }
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();


        int[] numbers = new int[size];


        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = input.nextInt();
        }


        System.out.print("Enter the target sum: ");
        int target = input.nextInt();


        findPairSum(numbers, target);

        input.close();
    }
}