import java.util.*;
public class IsPrime
{
    public static void main(String args[])
    {
        System.out.print("Enter a Number\t:");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int flag=0;
        if (num<2)
        {
            flag=1;
        }
        else
        {
            for(int i=2;i<num;i++)
            {
                if(num%i==0)
                {
                    flag=1;
                    break;
                }
            }
            if  (flag==1)
            {
                System.out.println(num+" is not a prime number");
            }
            else
            {
                System.out.println(num+" is a prime number");
            }
        }
        sc.close();
    }
}