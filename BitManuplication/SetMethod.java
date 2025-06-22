package BitManuplication;
import java.util.*;
public class SetMethod
{
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number\t:");
        int num=input.nextInt();
        System.out.print("Enter Position\t:");
        int pos=input.nextInt();
        int bit_mask=1<<pos;
        int new_num=bit_mask | num;
        System.out.println(new_num);
    }
}
