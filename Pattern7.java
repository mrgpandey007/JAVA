public class Pattern7
{
    public static void main(String arg[])
    {
        int j,n=20;
        for(int i=0;i<n;i++)
        {
            for(j=n-i;j>0;j--)
            {
                System.out.print("   ");
            }
            for(j=0;j<(2*(i+1)-1);j++)
            {
                System.out.print(" X ");
            }
            System.out.println();
        }
        for(int i=n;i>=0;i--)
        {
            for(j=n-i;j>0;j--)
            {
                System.out.print("   ");
            }
            for(j=0;j<(2*(i+1)-1);j++)
            {
                System.out.print(" X ");
            }
            System.out.println();
        }
    }
}
