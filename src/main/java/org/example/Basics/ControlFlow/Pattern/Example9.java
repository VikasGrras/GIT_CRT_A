package org.example.Basics.ControlFlow.Pattern;

public class Example9 {
  /*  *(1,1)       *(1,5)//5==5-1+1
        *(2,2)   *(2,4)//4==5-2+1
          *(3,3)//3=5-3+1
        *(4,2)   *(4,4)
      *(5,1)       *(5,5)            */
  public static void main(String[] args) {
      int n=5;
      for(int i=1;i<=n;i++){
          for(int j=1;j<=n;j++){
              if(i==j||j==n-i+1)
              System.out.print("* ");
              else System.out.print("  ");
          }
          System.out.println();
      }

  }
}
