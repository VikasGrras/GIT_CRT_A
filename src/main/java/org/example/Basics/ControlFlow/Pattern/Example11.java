package org.example.Basics.ControlFlow.Pattern;

public class Example11 {
  /*  A
      BB
      CCC
      DDDD
      EEEEE   */
    public static void main(String[] args) {
      char c='A';
        for(int i=1;i<=5;i++){
          for(int j=1;j<=i;j++){
            System.out.print(c);
          }
          c++;
          System.out.println();
        }

    }
}
