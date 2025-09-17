package org.example.Basics.ControlFlow.Pattern;

public class Main {
    //*(1,1)
    //*(2,1)*(2,2)
    //*(3,1)*(3,2)*(3,3)
    //****(4,4)
    //*****(5,5)
    public static void main(String[] args) {
    //row=5 column=5
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
