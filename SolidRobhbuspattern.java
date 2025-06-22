public class SolidRobhbuspattern
{
    public static void main(String args[])
    {
        int j;
        for(int i=0;i<5;i++)
        {
            for(j=1;j<(5-i);j++)
            {
                System.out.print("   ");
            }
            for(j=0;j<5;j++)
            {
                System.out.print(" X ");
            }
            System.out.println();
        }
    }
}
