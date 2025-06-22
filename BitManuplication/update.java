package BitManuplication;
import java.util.*;
public class update
{
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number\t:");
        int num=input.nextInt();
        System.out.print("Enter Position\t:");
        int pos=input.nextInt();
        System.out.println(0+" or "+1+"?\t:");
        int ch=input.nextInt();
        if (ch==1)
        {
            int bit_mask=~(1<<pos);
            int new_num=bit_mask & num;
            System.out.println("New Number\t:"+new_num);
        }
        else
        {
            int bit_mask=1<<pos;
            int new_num=bit_mask | num;
            System.out.println("New Number\t:"+new_num);
        }
    }
}
