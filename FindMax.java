import java.util.Scanner;

public class FindMax{
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
        //Get the elements in the array from user
    System.out.println("Enter the number of elements:");
     int size = scanner.nextInt();

    //Create and populate the array
        int[] arr = new int[size];
         System.out.println("Enter " + size + " integer(s) one at a time.");

         for(int i=0; i < size; i++){
             System.out.println("Element [" + i +"]: ");
             arr[i] = scanner.nextInt();
         }

        //Getting Max and Index
        int maxValue = arr[0];
         int maxIndex = 0;
         for(int i = 0; i < arr.length; i++){
             if (arr[i] > maxValue){
                 maxValue = arr[i];
                 maxIndex = i;
             }
         }
         //Display results
        System.out.println("\n==========Results==========");
         System.out.println("Maximum Value " + maxValue);
        System.out.println("Found at Index: " + maxIndex);
        System.out.println("=============================");

        scanner.close();
    }
}