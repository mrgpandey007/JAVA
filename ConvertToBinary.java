import java.util.Scanner;
public class ConvertToBinary
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number\t:");
        int i=0,bin=0,rem,a=sc.nextInt();
        while(a>0)
        {
            rem=a%2;
            if(rem==1)
            {
                bin+=(Math.pow(10, i));
            }
            
            i++;
            a/=2;
        }
        System.out.print("Binary Representation of "+a+" is "+bin);
        sc.close();
    }
}
