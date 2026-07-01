import java.util.Scanner; 

public class FindMax { 

    public static void main(String[] args) { 

        Scanner scanner = new Scanner(System.in); 

        System.out.print("Enter the number of elements: "); 
        int n = scanner.nextInt(); 

        int[] numbers = new int[n]; 

        System.out.println("Enter the elements: "); 
        for (int i = 0; i < n; i++) { 
            numbers[i] = scanner.nextInt(); 
        } 

        int max = findMax(numbers); 
        System.out.println("The maximum value is: " + max); 

        scanner.close(); 
    } 

    public static int findMax(int[] arr) { 
        int max = arr[0]; 
        for (int i = 1; i < arr.length; i++) { 
            if (arr[i] > max) { 
                max = arr[i]; 
            } 
        } 
        return max; 
    } 
} 

}
