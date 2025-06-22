public class Pattern4
{
    public static void main(String args[])
    {
        for(int i=0;i<5;i++)
        {
            for(int j=0;j<5-i;j++)
            {
                System.out.print("   ");
            }
            for(int t=0;t<i+1;t++)
            {
                System.out.print(" X ");
            }
            System.out.println();
        }
    }
}
