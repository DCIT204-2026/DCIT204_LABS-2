import java.util.Arrays;
import java.util.Scanner;

public static int[] findMax (int[] array, int n) {
    int max = array[0];
    int index = 0;
    for (int i = 1; i < n; i++) {
        if (array[i] > max) {
            max = array[i];
        }
        if (max != array[0]) index = i;
    }
    return new int[] {max, index};
}

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int n = 0;
    int[] res = null;
    System.out.println("Let's find the max!");

    System.out.print("Enter length of the array: ");
    n = input.nextInt();
    int[] array = new int[n];

    for (int i = 1; i <= n; i++) {
        System.out.print("\nEnter element " + i + " : ");
        array[i - 1] = input.nextInt();
    }
    res = findMax(array, n);
    System.out.println("\n<============Search result============>");
    System.out.println("The maximum value is: " + res[0]);
    System.out.println("The maximum occurs at index: " + res[1]);
    input.close();
}