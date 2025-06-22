package Array;
import java.util.Scanner;
public class D2Array
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Row\t:");
        int row=sc.nextInt();
        System.out.print("Enter colume\t:");
        int col=sc.nextInt();
        int arr[][]=new int[row][col];
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                System.out.print("Enter "+"["+(i)+"]"+"["+(j)+"] data\t:");
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter data to be search\t:");
        int key=sc.nextInt();
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                if(arr[i][j]==key)
                {
                    System.out.print(key+" FOUND at "+"["+(i)+"]"+"["+(j)+"]");
                }
            }
        }
    }
}
