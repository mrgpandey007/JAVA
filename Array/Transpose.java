package Array;
import java.util.*;
public class Transpose
{
    public static void transpose(int ar[][],int r,int c)
    {
        int temp;
        for(int i=0;i<r/2;i++)
        {
            for(int j=i+1;j<c;j++)
            {
                System.out.println("Han bhai"+i+"<-i j->"+j);
                temp=ar[i][j];
                ar[i][j]=ar[j][i];
                ar[j][i]=temp;
            }
        }
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Rows\t:");
        int row=sc.nextInt();
        System.out.print("Enter columns\t:");
        int col=sc.nextInt();
        int[][] arr=new int[row][col];
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("Transpose :\n");
        transpose(arr, row, col);
        for(int i=0;i<col;i++)
        {
            for(int j=0;j<row;j++)
            {
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
    }
}