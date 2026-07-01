import java.util.Scanner;

public static int findMax (int[] array, int n) {
    int max = array[0];
    for (int i = 1; i < n; i++) {
        if (array[i] > max) {
            max = array[i];
        }
    }
    return max;
}

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int n = 0;
    System.out.println("Let's find the max!");

    System.out.print("Enter length of the array: ");
    n = input.nextInt();
    int[] array = new int[n];

    for (int i = 1; i <= n; i++) {
        System.out.print("\nEnter element " + i + " : ");
        array[i - 1] = input.nextInt();
    }
    System.out.println("\nThe maximum value is: " + findMax(array, n));
    input.close();
}