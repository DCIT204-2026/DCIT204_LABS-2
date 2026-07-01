
import java.util.Arrays;
import java.util.Scanner;

class Findmax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What is the size of your array? ");
        int arraysize = scanner.nextInt();
        System.out.println();
        int arr[] = new int[arraysize];

        for (int i = 0; i < arraysize; i++) {
            System.out.print("Enter element " + (i + 1) + " : ");
            arr[i] = scanner.nextInt();
        }
        int max = arr[0];
        int index = 0;
        for (int j = 0; j < arraysize; j++) {
            if (arr[j] > max) {
                max = arr[j];
                index = j + 1;
            }

        }
        System.out.println();
        System.out.print("The Array is: ");
        System.out.println(Arrays.toString(arr));
        System.out.println("Max number is: " + max);
        System.out.println("Element number: " + index);

    }
}
