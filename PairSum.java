 import java.util.Scanner;
// Brute force
 public class PairSum{
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

         //Get array size
         System.out.println("Enter number of elements: ");
         int size = scanner.nextInt();

         //Create and populate the array
         int[] arr = new int[size];
         System.out.println("Enter " + size + " elements one by one");

         for (int i = 0; i < size; i++) {
             System.out.println("Enter[" + i + "]:");
             arr[i] = scanner.nextInt();
         }
         //Get the target sum
         System.out.println("\nEnter the target sum:");
         int target = scanner.nextInt();

         //Brute force search
         System.out.println("==========RESULTS==========");
         boolean found = false;

         for (int i = 0; i < arr.length - 1; i++) {
             for (int j = i + 1; j < arr.length; j++) {
                 if (arr[i] + arr[j] == target) {
                     System.out.println("Pair found!");
                     System.out.println("Index" + i + "=" + arr[i]);
                     System.out.println("Index" + j + "=" + arr[j]);
                     System.out.println("Equation: " + arr[i] + "+" + arr[j] + "=" + target);
                      found = true;
                     break; //stops after first matching pair
                 }
             }
             if(found) break;
         }
         if(!found){
             System.out.println("No pair found to match " + "." );
         }
         System.out.println("=============================");
         scanner.close();
             }

         }
