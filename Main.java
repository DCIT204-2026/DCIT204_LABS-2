import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your preferred size for the array: " );
        int preferredSize = scan.nextInt();
        int [] arr = new int[preferredSize];

        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i < arr.length; i++){
            arr[i] = scan.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(FindMaximum.find_Max(arr));

        System.out.println();
        // for PairSum
        System.out.println("Enter the targetSum for the array : ");
        int targetSum = scan.nextInt();
        System.out.println(PairSum.pairSum(arr, targetSum));
    }
}
