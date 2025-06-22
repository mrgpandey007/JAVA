package Recursion;
import java.util.*;
public class SumOfNNumber
{
    public static int sumN(int num,int sum)
    {
        if(num==0)
        {
            return sum;
        }
        return sumN(num-1,sum+num);
    }
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a Number\t:");
        int num=input.nextInt();
        System.out.println(sumN(num,0));
        input.close();
    }

}