import java.util.Scanner;
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        while(n <= 0){
            System.out.println("Enter an integer greater than zero: ");
            n = scanner.nextInt();
        }

        int [] array = new int[n];

        System.out.println("Enter "+ n + " elements in the array: ");

        for(int i = 0; i < n; i++) {
            System.out.println("Element [" + i + "]");
            array[i] = scanner.nextInt();
        }

        System.out.println("Enter target sum: ");
        int targetSum = scanner.nextInt();


        boolean found = false;

        for(int i = 0; i < n; i++) {
            for(int j = i+1; j < n && !found; j++) {
                if(array[i] + array[j] == targetSum) {
                    System.out.println("Pair found at indices: "+  i + " and " + j );
                    System.out.println(array[i] + " + " + array[j]+ " = " + targetSum);
                    found = true;
                }
            }
        }
        if(!found){
            System.out.println("No pair found that sums up to " + targetSum);
        }
    }
}
