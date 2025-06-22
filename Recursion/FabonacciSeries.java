package Recursion;
public class FabonacciSeries
{
    public static void fabo(int num,int f1,int f2)
    {
        if(num==0|| num==1)
        {
            System.out.print(f2 +"\t");
            return;
        }
        System.out.print(f2+"\t");   
        fabo(num-1,f1+f2,f1);
    }
    public static void main(String[] args)
    {
        fabo(18, 1, 0);
    }
}