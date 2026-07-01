import java.util.Arrays;
import java.util.Scanner;

public class FindMax {
    public static final String ORANGE = "\u001b[38;5;208m";
    public static final String RESET = "\u001b[0m";
    public static final String RED = "\u001b[31m";
    public static final String BLUE = "\u001b[34m";


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //The user must input the size of his or her array.
        System.out.print(ORANGE+"Input the number of elements in your array: "+RESET);
        int size = scanner.nextInt();

        int[] array = new int[size];

        // The user must input the elements of the array
        for (int i = 0; i < size; i++) {
            System.out.print(BLUE+"Enter your element " + i + ": "+RESET);
            array[i] = scanner.nextInt();
        }

        // We need to find the maximum value or number and the index
        int maxNum= array[0];
        int maxIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maxNum) {
                maxNum = array[i];
                maxIndex = i;
            }
        }

        // SHOW THE RESULTS TO THE USER
        System.out.println(BLUE+" The Results Are As Follows ");
        System.out.println(ORANGE+"Maximum Value: " + maxNum+RESET);
        System.out.println(ORANGE+"Occurs at Index: " + maxIndex+RESET);

        scanner.close();
    }
}