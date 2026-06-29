import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner elements = new Scanner(System.in);


        System.out.print("Enter the number of elements in the array: ");
        int bulk = elements.nextInt();


        int[] figures = new int[bulk];

        System.out.println("For the " + bulk + " integer(s), enter one at a time:");
        for (int i = 0; i < bulk; i++) {
            System.out.print("  Element at [" + i + "]: ");
            figures[i] = elements.nextInt();
        }


        System.out.print("\nEnter the Target Sum: ");
        int target = elements.nextInt();

        boolean found = false;

        for (int i = 0; i < figures.length - 1; i++) {
            for (int j = i + 1; j < figures.length; j++) {
                if (figures[i] + figures[j] == target) {

                    // Step 5: Display the result when a pair is found
                    System.out.println("\n RESULTS: ");
                    System.out.println("Pair found!");
                    System.out.println("Index [" + i + "] = " + figures[i]);
                    System.out.println("Index [" + j + "] = " + figures[j]);
                    System.out.println("Equation: " + figures[i] + " + " + figures[j] + " = " + target);

                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        if (!found) {
            System.out.println("\n RESULTS:");
            System.out.println("No pair found that adds up to " + target + ".");
        }

        elements.close();
    }
}
