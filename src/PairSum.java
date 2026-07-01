import java.util.Scanner;

public class PairSum {
    public static final String RESET = "\u001b[0m";
    public static final String LEMON_GREEN = "\u001b[38;5;154m";
    public static final String PURPLE= "\u001b[35m";
    public static final String RED = "\u001b[31m";
    public static final String BLUE = "\u001b[34m";


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //The user must input the size of his or her array.
        System.out.print(PURPLE+"Please Enter the size of your array: "+RESET);
        int size = scanner.nextInt();

        int[] array = new int[size];

        // The user must input the elements of the array
        for (int i = 0; i < size; i++) {
            System.out.print(LEMON_GREEN+"Enter your element " + i + ": "+RESET);
            array[i] = scanner.nextInt();
        }

        //The user should input the target sum
        System.out.print(PURPLE+"Please Enter the Target Sum: "+RESET);
        int targetSum = scanner.nextInt();

        // The Brute Force Search (Nested Loops)
        boolean found = false;

        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == targetSum) {
                    System.out.println(LEMON_GREEN+"Pair Found"+RESET);
                    System.out.println(BLUE+"Index 1: " + i+RESET );
                    System.out.println(BLUE+"Index 2: " + j+RESET);
                    System.out.println(BLUE+"Value 1: " + array[i]+RESET);
                    System.out.println(PURPLE+"Equation: " + array[i] + " + " + array[j] + " = " + targetSum+RESET);
                    found = true;
                    break;
                    // It removes duplicate prints
                }
            }
            if (found) {
                break;
                       }
            }

        if(!found) {
            System.out.println(RED+"No pair exists whose sum equals " + targetSum+RESET);
        }

        scanner.close();
    }
}
