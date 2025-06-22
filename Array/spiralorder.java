package Array;
import java.util.Scanner;
public class spiralorder
{
    public static void sprial(int arr[][],int row,int col)
    {
        int s_row=0;
        int e_row=row-1;
        int s_col=0;
        int e_col=col-1;
        while (s_row<=e_row || s_col<=e_col)
        {
            for(int r=s_row;r<=e_col;r++)
            {
                System.out.print(arr[s_row][r]+"\t");
            }
            s_row++;
            for(int r=s_row;r<=e_row;r++)
            {
                System.out.print(arr[r][e_col]+"\t");
            }   
            e_col--;
            for(int c=e_col;c>=s_col;c--)
            {
                System.out.print(arr[e_row][c]+"\t");
            }
            e_row--;
            for(int c=e_row;c>=s_row;c--)
            {
                System.out.print(arr[c][s_col]+"\t");
            }
            s_col++;
        }
    }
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
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.print("Sprial order is\t:");
        sprial(arr, row, col);
    }
}