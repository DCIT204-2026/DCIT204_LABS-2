import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int numOfElements = input.nextInt();

        int[] elements = new int[numOfElements];

        System.out.println("Enter each array element one at a time: ");
        for(int i = 0; i < numOfElements; i++ ){
            elements[i] = input.nextInt();
        }

        int max = 0;
        int maxIndex = 0;
        for(int i = 0; i < elements.length; i++){
            if(elements[i] > max){
                max = elements[i];
                maxIndex = i;
            }
        }
        System.out.println("Maximum value: " + max);
        System.out.println("Index: " + maxIndex);
        input.close();
    }
}
