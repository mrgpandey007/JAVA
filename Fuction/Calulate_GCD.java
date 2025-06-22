package Fuction;
import java.util.*;
public class Calulate_GCD
{
    public static int gcd(int x,int y)
    {
        int tmep,g=1;
        if(x>y)
        {
            tmep=y;
        }
        else
        {
            tmep=x;
        }
        for(int i=1;i<tmep+1;i++)
        {
            if(x%i==0 && y%i==0)
            {
                g=i;
            }
        }
        return g;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter First Number\t:");
        int num1=sc.nextInt();
        System.out.print("Enter second number\t:");
        int num2=sc.nextInt();
        System.out.print("GCD \t:");
        System.out.println(gcd(num1,num2));
    }    
}
