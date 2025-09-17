package org.example.Basics.ControlFlow.Pattern;

public class Example12 {
  /*     A
        ABA
       ABCBA
      ABCDCBA
     ABCDEDCBA    */
  public static void main(String[] args) {
      int n=5;
      for(int i=0;i<n;i++){
          char c='A';
          int mid=(i*2+1)/2;
          for(int j=1;j<n-i;j++){
              System.out.print(" ");
          }
          for(int k=0;k<i*2+1;k++){
              System.out.print(c);
              if(k<mid)
              c++;
              else c--;
          }
          System.out.println();
      }
  }
}
