import java.util.Scanner;

public class FindMax {
    public FindMax() {
    }

    public static void main(String[] var0) {
        Scanner var1 = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int var2 = var1.nextInt();
        int[] var3 = new int[var2];

        for (int var4 = 0; var4 < var2; ++var4) {
            System.out.print("Enter element " + (var4 + 1) + ": ");
            var3[var4] = var1.nextInt();
        }

        int var6 = var3[0];

        for (int var5 = 1; var5 < var2; ++var5) {
            if (var3[var5] > var6) {
                var6 = var3[var5];
            }
        }

        System.out.println("The maximum element is: " + var6 + "at index " + findMaxIndex(var3, var6));
        var1.close();
    }

    public static int findMaxIndex(int[] var0, int var1) {
        for (int var2 = 0; var2 < var0.length; ++var2) {
            if (var0[var2] == var1) {
                return var2;
            }
        }

        return -1;
    }
}