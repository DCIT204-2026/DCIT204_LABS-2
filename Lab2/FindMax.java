import java.util.Scanner;


public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements of the array: ");
        
        int numberOfElements = scanner.nextInt();
        int[] myArray = new int[numberOfElements];

        for (int i = 0; i < numberOfElements; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            myArray[i] = scanner.nextInt();
        }

        // We assume the first element is the maximum
        int max = myArray[0];
        for (int i = 1; i < numberOfElements; i++) {
            if (myArray[i] > max) {
                max = myArray[i];
            }
        }
        System.out.println("The maximum value in the array is: " + max + " at index " + findIndex(myArray, max));

        scanner.close();    
    }

    public static int findIndex(int[] array, int value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }
}