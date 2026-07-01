import java.util.Scanner;

public class PairSumBruteForce {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array:");
        int size = input.nextInt();

        int[] numbers = new int[size];

        //  Input array elements
        for (int i = 0; i < size; i++) {
            System.out.println("Enter element" + i + ":");
            numbers[i] = input.nextInt();
        }
        // Input for the target sum.
        System.out.println("Enter the target sum:");
        int target = input.nextInt();

        boolean found = false;

        //  Brute Force Search.
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] + numbers[j] == target) {

                    System.out.println("Index 1 : " + i);
                    System.out.println("Value 1 : " + numbers[i]);

                    System.out.println("Index 2 : " + j);
                    System.out.println("Value 2 : " + numbers[j]);

                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);

                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }
        if (!found){
            System.out.println("No pair was found for the target:" + target);
        }
        input.close();
    }
}