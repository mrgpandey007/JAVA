package Sorting;
public class MergeSort
{
    public static void merge(int ar[],int s,int e)
    {
        int temp[]=new int[e+1];
        int mid=(s+e)/2,k=s;
        int i=s;
        int j=mid+1;
        while(i<=mid&&j<=e)
        {
            if(ar[i]<ar[j])
            {
                temp[k++]=ar[i++];
            }
            else
            {
                temp[k++]=ar[j++];
            }
        }
        while(i<=mid)
        {
            temp[k++]=ar[i++];
        }
        while(j<=e)
        {
            temp[k++]=ar[j++];
        }
        for(i=s;i<=e;i++)
        {
            ar[i]=temp[i];
        }
    }
    public static void mergesort(int ar[],int s,int e)
    {
        int mid;
        if(s<e)
        {
            mid=(s+e)/2;
            mergesort(ar, s, mid);
            mergesort(ar, mid+1, e);
            merge(ar, s, e);
        }
    }
    public static void displayArray(int aar[])
    {
        for(int i=0;i<aar.length;i++)
        {
            System.out.print(aar[i]+"\t");
        }
        System.out.println();
    }
    public static void main(String[] args)
    {
        int arr[]={20,15,18,3,78,12,0};
        System.out.print("Array before sorting\t:");
        displayArray(arr);
        mergesort(arr, 0, arr.length-1);
        System.out.print("Array after sorting\t:");
        displayArray(arr);
    } 
}