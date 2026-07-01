import java.util.Scanner;

public class FindMax {
    public static void main (String[] args){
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

        findMaxValue(inputArray);
        scanner.close();
    }

    public static void findMaxValue(int[] array){
        int max = 0;
        int maxIndex = 0;
        for (int i = 0; i < array.length; i++){
            if (array[i] > max){
                max = array[i];
                maxIndex = i;
            }
        }
        System.out.println("Maximum value: " + max);
        System.out.println("Index of maximum value: " + maxIndex);
    }
}

