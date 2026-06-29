public class PairSum {
    public static String pairSum(int[] arr, int targetSum) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == targetSum) {
                    return "Indexes %d and %d with values %d and %d sum to %d + %d = %d".formatted(i, j, arr[i], arr[j], arr[i], arr[j], targetSum);
                }
            }
        }
        return "No pair found that sums to " + targetSum;
    }
    // time complexity of O(n^2) due to the nested loops looping through the entire array
}
