package org.example.Basics.ControlFlow;

public class IfElse {
    //wap to find the greatest among 3
    public static void main(String[] args) {
        int a=94;
        int b=76;
        int c=120;
       int largest= (a>b)?(a>c)?a:c:(b>c)?b:c;
        System.out.println(largest);
    }

}
