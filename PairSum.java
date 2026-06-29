import java.util.Scanner;

public class PairSum{
    public static void main(String[] args) {

        Scanner scanner = new scanner(System.in);

        System.out.println("Enter number of elemnets: ");
        int n = scanner.nextInt();
        int[] arr = new int[n]

        System.out.println("Enter" + n + "values: ");
        for (int i =0; i < n; i++){
            arr[i] = scanner.nextInt();
        }
        System.out.println("Enter Target Sum: ");
        int targetSum = scanner.nextInt();


        FindPair(arr, targetSum);

        scanner.close();
    }

    public static void FindPair(int[] arr, int targetSum) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == targetSum) {
                    System.out.printrln("\nPair Found!");
                    System.out.printrln("Index for First Number: " + i);
                    System.out.printrln("Index for Second Number: " + j);
                    System.out.printrln("Value for First Number: " + arr[i]);
                    System.out.printrln("Value for Second Number: " + arr[j]);
                    System.out.println("Equation:" + arr[i] + " + " + arr[j] + " = "  + targetSum);

                    return;
                }
            }
        }
        System.out.println("No pair exists with sum = " + targetSum);
    }
}