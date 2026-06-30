import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int arraySize = input.nextInt();

        int[] elements = new int[arraySize];
        System.out.println("Enter all the elements of the array one at a time: ");
        for(int i = 0; i < arraySize; i++){
            elements[i] = input.nextInt();
        }

        System.out.print("Enter a target sum: ");
        int target = input.nextInt();

        boolean found = false;
        for(int i = 0; i < elements.length; i++){
            for(int j = 0; j < elements.length; j++){
                if(elements[i] + elements[j] == target){
                    System.out.println("Index 1: " + i + ", Value: " + elements[i]);
                    System.out.println("Index 2: " + j + ", Value: " + elements[j]);
                    System.out.println("Equation = " + elements[i] + " + " + elements[j] +  " = " + target);
                    found = true;
                    break;
                }
            }
            if(found){
                break;
            }
        }
        if(!found){
            System.out.println("No elements add up to " + target);
        }

        input.close();
    }
}


    

