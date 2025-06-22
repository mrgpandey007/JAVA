import java.util.*;
public class SumOfNnatualNumber
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number\t:");
        int n=sc.nextInt();
        int or_n=n,sum=0;
        while(n>0)
        {
            sum+=n;
            n--;
        }
        System.out.print("Sum of "+or_n+" \t:"+sum);
        sc.close();
    }
}
