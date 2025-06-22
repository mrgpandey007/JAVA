package BitManuplication;
import java.util.*;
public class Conversion
{
    public static int binarytodecimal(int num)
    {
        int temp=0,i=0;
        while(num>0)
        {
            if(num%10!=0)
            {
                temp+=Math.pow(2, i);
            }
            i++;
            num=num/10;
        }
        return temp;
    }
    public static int decimaltobinary(int num)
    {
        int temp=0;
        int i=0;
        while(num>0)
        {
            if(num%2!=0)
            {
                temp+=Math.pow(10,i);
            }
            num/=2;
            i++;
        }
        return temp;
    }
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Binary Number\t:");
        int num1=input.nextInt();
        System.out.println((binarytodecimal(num1)));
        System.out.print("Enter Decimal Number\t:");
        int num2=input.nextInt();
        System.out.print((decimaltobinary(num2)));
    }
}
