package Fuction;

import java.util.Scanner;

public class SumOfTwoNumber
{
    public static int sum(int x,int y)
    {
        return x+y;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter First Number\t:");
        int num1=sc.nextInt();
        System.out.print("Enter second number\t:");
        int num2=sc.nextInt();
        System.out.print("Sum is\t:");
        System.out.println(sum(num1,num2));
    }
}
