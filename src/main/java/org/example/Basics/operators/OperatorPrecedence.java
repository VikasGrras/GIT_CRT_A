package org.example.Basics.operators;

public class OperatorPrecedence {
    public static void main(String[] args) {
        int a=20;//21
        int b=40;//
        System.out.println(a++ + --b / --a % a++ * (++a +b--));
       //20+39/20%20*(22+39)
        //20+1*61=81
    }
}
