import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int size = input.nextInt();

        int[] array = new int[size];


        for(int i = 0; i < size; i++){

            System.out.print("Enter element " + i + ": ");
            array[i] = input.nextInt();

        }


        int max = array[0];
        int index = 0;


        for(int i = 1; i < array.length; i++){

            if(array[i] > max){

                max = array[i];
                index = i;

            }

        }


        System.out.println("Maximum value: " + max);
        System.out.println("Index: " + index);

        input.close();
    }
}