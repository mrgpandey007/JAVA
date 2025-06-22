package Recursion;
public class XkiPowerN
{
    public static int power(int num,int pos)
    {
        if(pos==0)
        {
            return 1;
        }
        else
        {
            return num*power(num, pos-1);
        }
    }
    public static void main(String[] args)
    {
        System.out.println(power(2,6));
    }
}
