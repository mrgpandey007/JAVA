package Fuction;

import java.util.Scanner;

public class AverageOfThreeNumber
{
    public static float average(int x,int y,int z)
    {
        return (x+y+z)/3;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number 1\t:");
        int num1=sc.nextInt();
        System.out.print("Enter Number 2\t:");
        int num2=sc.nextInt();
        System.out.print("Enter Number 3\t:");
        int num3=sc.nextInt();
        float avg=average(num1, num2, num3);
        System.out.println("Average\t:"+avg);
    }
}
