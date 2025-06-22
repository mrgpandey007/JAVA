public class Butterflypattern
{
    public static void main(String args[])
    {
        int j;
        for(int i=0;i<5;i++)
        {
            for (j=0;j<i+1;j++)
            {
                System.out.print(" X ");
            }
            for(j=0;j<((4-i)*2);j++)
            {
                System.out.print("   ");
            }
            for (j=0;j<i+1;j++)
            {
                System.out.print(" X ");
            }
            System.out.println();
        }
        for(int i=4;i>=0;i--)
        {
            for (j=0;j<i+1;j++)
            {
                System.out.print(" X ");
            }
            for(j=0;j<((4-i)*2);j++)
            {
                System.out.print("   ");
            }
            for (j=0;j<i+1;j++)
            {
                System.out.print(" X ");
            }
            System.out.println();
        }
    }
}
