import java.util.Scanner;

public class PairSum {
    public static int input(String prompt) {
        System.out.println(prompt);

        Scanner scanner = new Scanner(System.in);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid. Enter an integer: ");
            scanner.next();
        }
        int n = scanner.nextInt();
        return n;
    }

    public static int[] input(String prompt, int n) {
        System.out.println(prompt);

        try (Scanner scanner = new Scanner(System.in)) {
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                System.out.print("Enter Element " + (i + 1) + ": ");
                while (!scanner.hasNextInt()) {
                    System.out.print("Invalid. Enter an integer: ");
                    scanner.next();
                }
                arr[i] = scanner.nextInt();
            }

            return arr;
        }
        
    }

    public static boolean findPairSum(int _n, int _targetSum, int[] _array) {
        for (int i = 0; i < _n-1; i++) {
            for(int j = i+1; j < _n; j++){

                if(_array[i] > _targetSum){
                    System.out.println("Out of bouds for " + _array[i] + " and " + _array[j]);
                }else if(_array[i] + _array[j] == _targetSum){
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Values: " + _array[i] + " and " + _array[j]);
                    System.out.println("Equation: " + _array[i]+ " + " + _array[j] + " = " + _targetSum);
                
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int n = input("Enter number of array elements");
        int targetSum = input("Enter target sum");
        int[] array = input("Enter array elements", n);
        
        boolean pairFound = findPairSum(n, targetSum, array);

        if(!pairFound){
            System.out.println("No two pairs add up to target sum from the array!");
        }
    }
}
