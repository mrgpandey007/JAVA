package BitManuplication;
import java.util.*;
public class CheckPower2
{
    public static boolean checkpow2(int num)
    {
        if(num==0 || num==1)
        {
            return false;
        }
        else
        {
            if((num & (num-1))==0)
            {
                return true;
            }
        }
        return false;
    }
    public static void main(String args[])
    {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a Number\t:");
        int num=input.nextInt();
        System.out.println(checkpow2(num));
    }   
}
