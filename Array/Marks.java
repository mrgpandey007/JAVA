package Array;

import java.util.Scanner;

public class Marks
{
    public static void main(String args[])
    {
        int[] marks=new int[6];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<6;i++)
        {
            System.out.print("Enter Subject "+(i+1)+" marks\t:");
            marks[i]=sc.nextInt();
        }
        System.out.println("\n\nHere Your marks\n");
        for(int i=0;i<6;i++)
        {
            System.out.println("Subject "+(i+1)+"\t:"+marks[i]);
        }
    }
}
