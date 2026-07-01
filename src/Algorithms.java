public class Algorithms {

    public static int[] findMax(int[] arr) {
        int max = 0;
        int index = 0;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > max) {
                max = arr[i];
                index = i;
            }
        }

        return new int[] {max, index};
    }

    public static void PairSum(int[] arr, int target) {
        boolean outcome = false;

        for(int i = 0; i < arr.length; i++) {
            for(int j = i + 1; j < arr.length; j++) {
                if(arr[i] + arr[j] == target) {
                    int result = arr[i] + arr[j];
                    System.out.println("indices are: " + i + " and " + j);
                    System.out.println("values are: " + arr[i] + " and " + arr[j]);
                    System.out.println("Equation is: " + arr[i] + " + " + arr[j] + " = " + result);
                    outcome = true;
                }
            }
        }
        if(!outcome) {
            System.out.println("Not_found");
        }
    }
}
