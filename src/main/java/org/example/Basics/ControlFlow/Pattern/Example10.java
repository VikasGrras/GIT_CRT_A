package org.example.Basics.ControlFlow.Pattern;

public class Example10 {
  /*           *(1,3)
       *(2,2)  *(2,3)  *(2,4)
     *(3,1)    *(3,3)    *(3,5)5==3+3-1
               *(4,3)
               *(5,3)   */
  public static void main(String[] args) {
      int n=7;
      int mid=n/2+1;
      for(int i=1;i<=n;i++){
          for(int j=1;j<=n;j++){
              if(j==mid||i+j==mid+1||j==mid+i-1)
                  System.out.print("* ");
              else System.out.print("  ");
          }
          System.out.println();
      }
  }
}
