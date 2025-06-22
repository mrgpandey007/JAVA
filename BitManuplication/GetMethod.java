package BitManuplication;
import java.util.*;
public class GetMethod 
{
    public static void main(String args[])
    {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number\t:");
        int n=input.nextInt();
        System.out.print("Enter position\t:");
        int pos=input.nextInt();
        int bit_mask=1<<pos;
        if( (bit_mask&n)==0)
        {
            System.out.println("Bit at "+pos+" is "+0);
        }
        else
        {
            System.out.println("Bit at "+pos+" is "+1);
        }
    }
}
