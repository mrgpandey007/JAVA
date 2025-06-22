package Sorting;

public class QuickSort
{
    public static int partition(int ar[],int s,int e)
    {
        int temp,pivot=ar[e],j=s-1;
        for(int i=s;i<=e;i++)
        {
            if(pivot>ar[i])
            {
                j++;
                temp=ar[i];
                ar[i]=ar[j];
                ar[j]=temp;
            }
        }
        j++;
        temp=ar[e];
        ar[e]=ar[j];
        ar[j]=temp;
        return j;
    }
    public static void quickSort(int ar[],int s,int e)
    {
        if(s<e)
        {
            int p=partition(ar, s, e);
            quickSort(ar, s, p-1);
            quickSort(ar, p+1, e);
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
        quickSort(arr,0,arr.length-1);
        System.out.print("Array after sorting\t:");
        displayArray(arr);
    }
}
