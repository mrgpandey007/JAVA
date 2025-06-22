package BitManuplication;
import java.util.*;
public class ClearMethod
{
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a Number\t:");
        int num=input.nextInt();
        System.out.println("Enter Position\t:");
        int pos=input.nextInt();
        int bit_mask=~(1<<pos);
        int new_num=bit_mask & num;
        System.out.println("New Number\t:"+new_num);
    }
}
