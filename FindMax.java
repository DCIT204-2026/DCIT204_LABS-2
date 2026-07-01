// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class FindMax {
   public FindMax() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("Enter the size of the array");
      int var2 = var1.nextInt();
      int[] var3 = new int[var2];
      System.out.println("Enter the elements of the array");

      for(int var4 = 0; var4 < var2; ++var4) {
         var3[var4] = var1.nextInt();
      }

      int[] var5 = findMax(var3);
      System.out.println("The maximum element in the array is: " + var5[0] + " at index " + var5[1]);
   }

   public static int[] findMax(int[] var0) {
      int var1 = var0[0];
      int var2 = 0;

      for(int var3 = 1; var3 < var0.length; ++var3) {
         if (var0[var3] > var1) {
            var1 = var0[var3];
            var2 = var3;
         }
      }

      return new int[]{var1, var2};
   }
}

