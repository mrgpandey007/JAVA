package Recursion;
import java.util.*;
public class Printsomenumber
{
    public static void printcountdown(int num)
    {
        if(num==0)
        {
            return;
        }
        System.out.println(num);
        printcountdown(num-1);
    }
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a Number\t:");
        int num=input.nextInt();
        printcountdown(num);
        input.close();
    }
}
