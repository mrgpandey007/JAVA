public class Pattern5
{
    public static void main(String args[])
    {
        int j;
        for(int i=0;i<5;i++)
        {
            for(j=4;j>i;j--)
            {
                System.out.print(" ");
            }
            for(j=0;j<i+1;j++)
            {
                System.out.print(i+1+" ");
            }
            System.out.println();
        }
    }
}
