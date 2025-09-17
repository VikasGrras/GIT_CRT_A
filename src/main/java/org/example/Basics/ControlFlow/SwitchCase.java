package org.example.Basics.ControlFlow;

public class SwitchCase {

    public static void main(String[] args) {
        byte value=3;//==
        final byte b=12;
       String s= switch (value){
            case b ->"h1";
            case 2 ->"h2";
            case 3 ->"h3";
            default ->"default";
        };
        System.out.println(s);
    }
}
