import java.util.Scanner;

public class FindMax {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number of elements: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " values: ");
        for (int i = 0; i<n; i++){
            arr[i] = scanner.nextInt();
        }

        long startTime = System.nanoTime();

        int max= FindMax(arr);
        int index = FindMaxIndex(arr);

        System.out.println("Maximum number is " + max);
        System.out.println("Index of maximum number is " + index);

        long endTime = System.nanoTime();

        System.out.println("Duration: " +  (endTime - startTime));

        scanner.close();
    }

    public static int FindMax(int[] arr){
        int max = arr[0];

        for (int i = 1; i < arr.length; i++){
            if (arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }

    public static int FindMaxIndex(int[] arr){
        int max = arr[0];
        int index = 0;

        for (int i = 1; i < arr.length; i++){
            if (arr[i] > max){
                max = arr[i];
                index = i;
            }
        }
        return index;
    }
}