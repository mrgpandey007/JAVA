package Fuction;
import java.util.*;
public class Fabbonic
{
    public static void fab(int n)
    {
        int f1=0,f2=1,f3=0;
        for(int i=0;i<n;i++)
        {
            System.out.print(f3+"\t");
            f3=f1+f2;
            f1=f2;
            f2=f3;
        }
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number\t:");
        int num=sc.nextInt();
        System.out.print("Fabbonics series\t:");
        fab(num);
    }
}