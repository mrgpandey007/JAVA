package Recursion;
import java.util.*;
public class Factorial
{
    public static int fact(int num)
    {
        if(num==1 || num==0)
        {
            return 1;
        }
        return num*fact(num-1);
    }
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a Number\t:");
        int num=input.nextInt();
        System.out.print("Factorial of "+num+" \t:"+fact(num));
        input.close();
    }
}
