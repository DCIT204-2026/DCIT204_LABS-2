import java.util.Scanner;

public class PairSum {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        System.out.println("Enter "+ size + " integers: ");
        for (int i = 0; i < size; i++){
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Enter the target sum value: ");
        int targetSum = scanner.nextInt();

        boolean pairFound = false;

        System.out.println("\n--- Search Results ---");
        for (int i = 0; i < numbers.length; i++){
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    System.out.println("Pair Found!");
                    System.out.println("Array indices  : " + i + " and " + j);
                    System.out.println("Values   : " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation : " + numbers[i] + " + " + numbers[j] + " = " + targetSum);
                    pairFound = true;
                    break;
                }
            }
            if (pairFound) break;
        }
        if (!pairFound) {
            System.out.println("There are no unique pairs in the array whose sum equals " + targetSum);
        }
        scanner.close();
    }
}
