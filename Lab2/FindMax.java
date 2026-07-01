import java.util.Scanner;
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array: ");
        int n = scanner.nextInt();


        while(n <= 0){
            System.out.println("Array size must be greater than 0. Please try again: ");
            n = scanner.nextInt();
        }

        int[] array = new int[n];

        System.out.println("Enter " + n + " elements in the array: ");
        for(int i = 0; i < n; i++){
            System.out.println("Element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        int max = array[0];
        int maxIndex = 0;

        for(int i = 1; i < n; i++){
            if(array[i] > max){
                max = array[i];
                maxIndex = i;
            }
        }
        System.out.println("------ Finding Max Element ------");
        System.out.println("Max element is " + max + " at index: " + maxIndex);
        scanner.close();
    }




}
