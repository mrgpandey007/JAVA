package BitManuplication;
import java.util.*;

import javax.print.DocFlavor.CHAR_ARRAY;
public class Count1s 
{
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        int count=0;
        while(num>0)
        {
            count++;
            num&=(num-1);
        }
        System.out.println(count);
    }
}
