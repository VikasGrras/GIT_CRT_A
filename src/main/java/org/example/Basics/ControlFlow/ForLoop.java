package org.example.Basics.ControlFlow;

public class ForLoop {
    //for loop
    //wap to print all even number upto 50
    //wap to print fibonacci series
    //0 1 1 2 3 5 8 13 21
    //1 (+2)3 (+3)6 (+4)10 (+5)15 (-2)13 (-3)10 (-4)6 (5)1
    //1 2 2 3 3 3 4 4 4 4 5 5 5 5 5
    //wap to print-> 1 -2 3 -4 5 -6 7 -8
    //wap to print factorial of number
    //1 4 9 16 25 36
    //1 8 27 64
    //wap to reverse of number 123 -> 321 using for loop
    //wap to check given number is palindrome or not
    //wap to print sum of digits of a number
    //wap to print sum of even and odd digits separately of number
    //wap to check given num is prime or not
    public static void main(String[] args) {
        int num=123456789;
        int evenSum=0;
        int oddSum=0;
        for(int i=1;num!=0;i++){
            if(i%2==0) {
                evenSum = evenSum + num % 10;//40+3=43*10+2=432*10+1=4321
            }else{
                oddSum =oddSum+num%10;
            }
            num=num/10;///10
        }
        System.out.println(evenSum+" "+oddSum);
}}
