package org.example.Basics.operators;

public class LogicalOperator {
    //and(&&) or(||) not(!)
    //and->TT=T FT=F TF=F FF=F
    //or->TT=T FT=T TF=T FF=F
    //not(!) unary operator=!T=F !F=T
    public static void main(String[] args) {
        System.out.println(("vikas"=="Vikas")||(23==2));
    }
}
