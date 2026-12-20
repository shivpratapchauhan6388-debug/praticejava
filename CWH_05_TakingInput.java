// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class CWH_05_TakingInput {
   public CWH_05_TakingInput() {
   }

   public static void main(String[] args) {
      System.out.println("Taking Input from the Use ");
      Scanner var1 = new Scanner(System.in);
      System.out.println("Enter number 1");
      int var2 = var1.nextInt();
      System.out.println("Enter number 2");
      int var3 = var1.nextInt();
      int var4 = var2 + var3;
      System.out.println("The sum of these number is");
      System.out.println(var4);
   }
}
