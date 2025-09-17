package org.example.Basics.ControlFlow;

public class While {
    //while->when we dont know number of iteration
    //wap to print all odd number upto 20
    public static void main(String[] args) {
       int num=1234;
       int rev=0;
       while(num!=0){
           rev=rev*10+num%10;
           num=num/10;
       }
        System.out.println(rev);

    }
}
