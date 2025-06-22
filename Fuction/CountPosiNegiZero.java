package Fuction;

import java.util.Scanner;

public class CountPosiNegiZero
{
    public static void main(String args[])
    {
        System.out.println("Press -1 to stop");
        Scanner sc=new Scanner(System.in);
        int count_posi=0,count_negi=0,count_0=0,num=0;
        while(true)
        {
            System.out.print("Enter Number\t:");
            num=sc.nextInt();
            if (num==-1)
            {
                break;
            }
            else if(num>0)
            {
                count_posi++;
            }
            else if (num<0)
            {
                count_negi++;
            }
            else
            {
                count_0++;
            }
        }
        System.out.println("You have entered");
        System.out.println("Postive"+count_posi);
        System.out.println("Negitive"+count_negi);
        System.out.println("Zero"+count_0);
    }
}
