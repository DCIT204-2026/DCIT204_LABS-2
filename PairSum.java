import java.util.Arrays;
import java.util.Scanner;

public static int[] pairSum (int[] array, int n, int t) {
    for (int i = 0; i < n -1; i++) {
        for (int j = i + 1; j < n; j++) {
            if (array[i] + array[j] == t) {
                return new int[] {i, j};
            }
        }
    }
    return null;
}

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int n = 0;
    int t = 0;
    System.out.println("Let's find the pair!");

    System.out.print("Enter the target value: ");
    t = input.nextInt();

    System.out.print("\nEnter length of the array: ");
    n = input.nextInt();
    int[] array = new int[n];

    for (int i = 1; i <= n; i++) {
        System.out.print("\nEnter element " + i + " : ");
        array[i - 1] = input.nextInt();
    }

    int[] res = pairSum(array, n, t);
    System.out.println("\n<=================Search result=================>");
    if (res == null) {
        System.out.println("No combination will give you the targeted value!");
    } else {
        System.out.println("The numbers of the pair are at indexes: " + Arrays.toString(pairSum(array, n, t)));
        System.out.println("The values are: " + array[res[0]] + " and " + array[res[1]]);
        System.out.println("And truly, we have: " + array[res[0]] + " + " + array[res[1]] + " = " + t);
    }
    input.close();

}