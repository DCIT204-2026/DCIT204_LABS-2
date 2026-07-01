import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("TASK 2: INTERACTIVE PAIR SUM");
        //Get array size
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        if (size < 2) {
            System.out.println("[-] Error: You need at least 2 elements to find a pair.");
            scanner.close();
            return;
        }

        int[] array = new int[size];

        System.out.println("\nEnter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        //Get target sum
        System.out.print("\nEnter the Target Sum: ");
        int targetSum = scanner.nextInt();

        boolean pairFound = false;

        //Brute Force Search
        System.out.println("\n-----------------------------------------");
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (array[i] + array[j] == targetSum) {
                    System.out.println("[+] Matching Pair Found!");
                    System.out.println("Indices  : " + i + " and " + j);
                    System.out.println("Values   : " + array[i] + " and " + array[j]);
                    System.out.println("Equation : " + array[i] + " + " + array[j] + " = " + targetSum);
                    pairFound = true;
                    break; 
                }
            }
            if (pairFound) break; 
        }

        if (!pairFound) {
            System.out.println("[-] No unique pair exists whose sum equals " + targetSum + ".");
        }
        scanner.close();
    }
}