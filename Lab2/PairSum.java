import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = input.nextInt();

        int[] array = new int[size];


        for(int i=0;i<size;i++){

            System.out.print("Enter value: ");
            array[i]=input.nextInt();

        }


        System.out.print("Enter target sum: ");
        int target=input.nextInt();


        boolean found=false;


        for(int i=0;i<size;i++){

            for(int j=i+1;j<size;j++){


                if(array[i]+array[j]==target){

                    System.out.println("Pair found");

                    System.out.println(
                    "Indices: "+i+" and "+j);


                    System.out.println(
                    "Values: "
                    +array[i]+" and "+array[j]);


                    System.out.println(
                    array[i]+" + "
                    +array[j]+" = "
                    +target);


                    found=true;

                }

            }

        }


        if(!found){

            System.out.println("No pair exists");

        }


        input.close();

    }
}