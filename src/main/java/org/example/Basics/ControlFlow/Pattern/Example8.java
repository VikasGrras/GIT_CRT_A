package org.example.Basics.ControlFlow.Pattern;

public class Example8 {
    /* 1      1
       12    21
       123  321
       12344321

 }*/
    public static void main(String[] args) {
      int n=4;
      for(int i=1;i<=n;i++){
          for(int j=1;j<=i;j++){
              System.out.print(j);
          }
          for(int m=1;m<=8-2*i;m++){
              System.out.print(" ");
          }
          for(int k=i;k>=1;k--){
              System.out.print(k);
          }
          System.out.println();
      }
    }

}
