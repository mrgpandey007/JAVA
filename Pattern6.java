public class Pattern6
{
    public static void main(String args[])
    {
        int level=10,j;
        for(int i=0;i<level;i++)
        {
            for(j=level-1-i;j>0;j--)
            {
                System.out.print("   ");
            }
            for(j=i+1;j>0;j--)
            {
                System.out.print(" "+j+" ");
            }
            for(j=1;j<i+1;j++)
            {
                System.out.print(" "+(j+1)+" ");
            }
            System.out.println();
        }
    }
}