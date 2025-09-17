package org.example.Basics.ControlFlow;

public class DOWhile {
    //when one iteration is must
    public static void main(String[] args) {
        int i=1;
        do{
            for(int j=0;j<5;j++){
                System.out.println(j);
            }
            i++;
        }while (i<=5);
    }
}
