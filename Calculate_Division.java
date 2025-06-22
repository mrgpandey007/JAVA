import java.util.*;
public class Calculate_Division
{
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter your percentage\t:");
        float percent=scan.nextFloat();
        if (percent>90 && percent<=100)
        {
            System.out.println("Grade=O");
        }
        else if(percent>80)
        {
            System.out.println("Grade=A+");
        }
        else if(percent>70)
        {
            System.out.println("Grade=A");
        }
        else if(percent>60)
        {
            System.out.println("Grade=B");            
        }
        else if(percent>50)
        {
            System.out.println("Grade=C");
        }
        else if(percent>40)
        {
            System.out.println("Grade=D");
        }
        else
        {
            System.out.println("Grade=F");
        }
        scan.close();
    }
}