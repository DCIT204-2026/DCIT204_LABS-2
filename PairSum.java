import java.util.Scanner;

public class PairSum {
    
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter array size: ");

        int n = scanner.nextInt();
        while (n <= 0) {
            System.out.println("Array size must be greater than 0. Please enter a valid size: ");
            n = scanner.nextInt();
        }

        int[] inputArray = new int[n];
        for (int i = 1; i <= n; i++){
            System.out.println("Enter element " + i + " :");
            inputArray[i - 1] = scanner.nextInt();
        }

        System.out.println("Enter the target sum: ");
        int targetSum = scanner.nextInt();

        findPairSum(inputArray, targetSum);
        scanner.close();
    }

    public static void findPairSum(int[] array, int targetSum){
        boolean found = false;
        for (int i = 0; i < array.length; i++){
            for (int j = i + 1; j < array.length; j++){
                if (array[i] + array[j] == targetSum){
                    System.out.println("Pair found at: " + i + ", " + j);
                    System.out.println("Pair found: (" + array[i] + ", " + array[j] + ")");
                    System.out.println("The resulting equation is: " + array[i] + " + " + array[j] + " = " + targetSum);
                    found = true;
                }
            }
        }
        if (!found){
            System.out.println("No pair was found with the given sum.");
        }
    }
}
