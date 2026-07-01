import java.util.Scanner;

public class FindMaxValue {

    public static int findLargest(int[] array) {
        int max = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }

        return max;
    }

    public static int findLargestIndex(int[] array) {
        int maxIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] > array[maxIndex]) {
                maxIndex = i;
            }
        }

        return maxIndex;
    }
}

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();

        int[] array = new int[size];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            array[i] = input.nextInt();
        }

        int largest = FindMaxValue.findLargest(array);
        int index = FindMaxValue.findLargestIndex(array);

        System.out.println("\nBelow is the largest value in your dataset and its index");
        System.out.println("Largest Value : " + largest);
        System.out.println("Index         : " + index);

        input.close();
    }
}