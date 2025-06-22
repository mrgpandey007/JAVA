package Fuction;
import java.util.*;
public class Power
{
    public static int power(int x ,int n)
    {
        int p=1;
        for(int i=1;i<n+1;i++)
        {
            p*=x;
        }
        return p;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number\t:");
        int x=sc.nextInt();
        System.out.print("Enter Power\t:");
        int n=sc.nextInt();
        System.out.print("Power\t:");
        System.out.println(power(x,n));
    }
}