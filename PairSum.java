import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        // Get array size
        System.out.print("Enter the number of elements in the array: ");
        int size = input.nextInt();


        int[] array = new int[size];


        // Getting array values
        System.out.println("Enter the array elements:");

        for (int i = 0; i < size; i++) {

            System.out.print("Element " + i + ": ");
            array[i] = input.nextInt();

        }


        // Targetting the sum
        System.out.print("Enter target sum: ");
        int target = input.nextInt();



        boolean found = false;



        // This is Brute force search
        for (int i = 0; i < size; i++) {

            for (int j = i + 1; j < size; j++) {


                if (array[i] + array[j] == target) {


                    System.out.println("\n===== Pair Found =====");

                    System.out.println(
                        "Indices: " + i + " and " + j
                    );

                    System.out.println(
                        "Values: " + array[i] + " and " + array[j]
                    );


                    System.out.println(
                        "Equation: " 
                        + array[i] + " + " 
                        + array[j] + " = " 
                        + target
                    );


                    found = true;

                    break;
                }

            }


            if(found){
                break;
            }

        }



        if(!found){

            System.out.println("\nNo pair found that adds up to " + target);

        }


        input.close();

    }
}