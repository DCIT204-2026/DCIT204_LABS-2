import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
    // algorithm implemetation

                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter number of elements: ");
                int size = scanner.nextInt();

                int[] numbers = new int[size];

                for (int i = 0; i < size; i++) {
                    System.out.print("Enter element " + i + ": ");
                    numbers[i] = scanner.nextInt();
                }

                int max = numbers[0];
                int index = 0;

                for (int i = 1; i < size; i++) {
                    if (numbers[i] > max) {
                        max = numbers[i];
                        index = i;
                    }
                }

                System.out.println("Maximum value: " + max);
                System.out.println("Index: " + index);

                scanner.close();
            }
        }



