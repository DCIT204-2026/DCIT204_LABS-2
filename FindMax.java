import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Asks the userto enter the size and the elemets of the array
        System.out.print("Enter the number of elements in an array: ");
        int n = scanner.nextInt();

        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        System.out.println();

        int[] result = FindMax.findMax(array);

        // if the array is empty then there is no max element, if not then go ahead to find the max        if (n == 0) {
        if(n == 0){
            System.out.println("Array is empty, no max element exists");
        } else {
            int[] result = FindMax.findMax(array);
            System.out.println("Max value is " + result[0] + " and is at index " + result[1]);
        }
    }

    public static int[] findMax(int[] array) {
        int max = array[0];
        int maxIndex = 0;
        int n = array.length;

        // Loops throght the length of the array
        for (int i = 0; i < n; i++) {
        // if an element in the array is greater than the max then that element becomes the new max
            if (array[i] > max) {
                max = array[i];
                maxIndex = i;
            }
        }
        // return the max element and the index
        return new int[] {max, maxIndex};
    }
}

