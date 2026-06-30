import java.util.Scanner;

public class FindMax {


    public static void findMaximum(int[] numbers) {

        int max = numbers[0];
        int index = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                index = i;
            }
        }

        System.out.println("\n===== RESULTS =====");
        System.out.println("Maximum Value: " + max);
        System.out.println("Index: " + index);
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();


        int[] numbers = new int[size];


        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = input.nextInt();
        }


        findMaximum(numbers);

        input.close();
    }
}