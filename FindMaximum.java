public class FindMaximum {
    public static String find_Max(int[] arr) {
        int max = Integer.MIN_VALUE; //O(1)
        int index = 0; // O(1)
        for (int i = 0; i < arr.length; i++) {
            // O(n)
            if (arr[i] > max) {
                max = arr[i];
                index = i;
            }
        }
        return "The maximum number is %d and it occurs at index %d".formatted(max, index);
    }
    // time complexity of O(n) since the highest growth factor here is O(n)
}