import java.util.*;
public class Young_Or_Old {
    public static  void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your age\t:");
        int age=sc.nextInt();
        if (age<35)
        {
            System.out.println("You are young");
        }
        else if(age==35)
        {
            System.out.println("Ohh My God");
        }
        else
        {
            System.out.println("you are old");
        }
        sc.close();
    }
}