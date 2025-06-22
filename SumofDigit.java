import java.util.*;
public class SumofDigit
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println();
        int sum=0,rem,num=sc.nextInt();
        while(num>0)
        {
            rem=num%10;
            sum+=rem;
            num/=10;
        }
        System.out.println(sum);
        sc.close();
    }
}
