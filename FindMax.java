import java.util.Scanner;

public class FindMax {

    public static int input(String prompt) {
        System.out.println(prompt);

        Scanner scanner = new Scanner(System.in);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid. Enter an integer: ");
            scanner.next();
        }
        int n = scanner.nextInt();
        return n;
    }

    public static int[] input(String prompt, int n) {
        
        System.out.println(prompt);
        try (Scanner scanner = new Scanner(System.in)) {
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                System.out.print("Enter Element " + (i + 1) + ": ");
                while (!scanner.hasNextInt()) {
                    System.out.print("Invalid. Enter an integer: ");
                    scanner.next();
                }
                arr[i] = scanner.nextInt();
            }

            return arr;
        }
        
    }

    public static void main(String[] args) {
        int n = input("Enter number of array elements");
        int[] array = input("Enter array elements", n);
        
        int maxIndex = 0;
        int max = array[maxIndex];

        for (int i = 1; i < n; i++) {
            if(array[i] > max){
                maxIndex = i;
                max = array[maxIndex];
            }
        }  

        System.out.println("Maximum is " + max);
        System.out.println("At index " + maxIndex);
    }
    
}
