package org.example.Basics.ControlFlow.Pattern;

public class Example6 {
  /*  *
      **
      ***
      ****
      *****
      ****
      ***
      **
      *   */
  public static void main(String[] args) {
      int n = 5;
      for (int i = 1; i < n * 2; i++) {
          int k = i;
          if (i > n) k = n * 2 - i;
          for (int j = 0; j < k; j++) {
              System.out.print("*");
          }
          System.out.println();
      }
  }
}
