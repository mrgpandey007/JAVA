package BitManuplication;
public class ComputeXOR
{
    public static int computeXOR(int num)
    {
        if(num%4==0)
        {
            return num;
        }
        else if(num%4==1)
        {
            return 1;
        }
        else if(num%4==2)
        {
            return num+1;
        }
        else
        {
            return 0;
        }
    }
    public static void main(String[] args)
    {
        System.out.println(6 & 1);
        System.out.println(6>>1);
    }
}
