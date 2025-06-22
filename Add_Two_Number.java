import java.util.*;
public class Add_Two_Number 
{
    public static void main(String args[])
    {
        int a,b,sum=0;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter First Number\t:");
        a=scan.nextInt();
        System.out.println("Enter second Number\t:");
        b=scan.nextInt();
        sum=a+b;
        System.out.println("Sum of "+a+"+"+b+" = "+sum);
        scan.close();
    }
}
