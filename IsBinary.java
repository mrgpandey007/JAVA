import java.util.Scanner;

public class IsBinary
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number\t:");
        int num=sc.nextInt();
        boolean flag=true;
        while(num>0)
        {
            if(num%10==1 || num%10==0)
            {
                num/=10;
            }
            else
            {
                flag=false;
                break;
            }
        }
        if(flag ==false)
        {
            System.out.print("Not Binary Number");
        }
        else
        {
            System.out.println("Binary Number");
        }
        sc.close();
    }
}
