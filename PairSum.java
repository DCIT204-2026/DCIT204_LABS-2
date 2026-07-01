import java.util.Scanner;
public class PairSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size = input.nextInt();
        int[] array = new int[size];
        System.out.println("Enter the elements of the array");
        for (int i = 0; i < size; i++) {
            array[i] = input.nextInt();
        }
        System.out.println("Enter the target sum");
        int target = input.nextInt();
        PairSum pairSum = new PairSum();
        int[] result = pairSum.findPairWithSum(array, target);
        if (result.length == 0) {
            System.out.println("No pair found with the given sum.");
        } else {
            System.out.println("Pair found with elements: " + result[0] + " and " + result[1] + " at indices: " + result[2] + " and " + result[3]);
        }
    }

    public int[] findPairWithSum(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    return new int[]{array[i], array[j], i, j};
                }
            }
        }
        return new int[0];
    }
}
