package Array;
import java.util.*;
public class LinearSearch
{
    public static int binarysearch(int arr[],int size,int key)
    {
        int low=0,high=size-1,mid;
        while (low<=high) 
        {
            mid=((low+high)/2);
            if(arr[mid]==key)
            {
                return mid;
            }
            else if (arr[mid]>key)
            {
                high=mid-1;
            }
            else
            {
                low=mid+1;
            }
        }
        return -1;
    }
    public static int linearsearch(int arr[],int size,int key)
    {
        for(int i=0;i<size;i++)
        {
            if(arr[i]==key)
            {
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Size\t:");
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++)
        {
            System.out.print("Enter data "+(i+1)+"\t:");
            arr[i]=sc.nextInt();
        }
        System.out.println();
        System.out.print("Enter data to be searched\t:");
        int pos=binarysearch(arr, size,sc.nextInt());
        if(pos==-1)
        {
            System.out.println("Data is not found in array");
        }
        else
        {
            System.out.println("Data is found at "+pos+" index");
        }
    }
}