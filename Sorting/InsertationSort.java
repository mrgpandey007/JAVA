package Sorting;

public class InsertationSort
{
    public static void insertationSort(int ar[])
    {
        int temp,max,j=0;
        for(int i=0;i<ar.length;i++)
        {
            max=ar[i];
            j=i-1;
            while(j>=0 && ar[j]>max)
            {
                temp=ar[j+1];
                ar[j+1]=ar[j];
                ar[j]=temp;
                j--;
            }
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
        insertationSort(arr);
        System.out.print("Array after sorting\t:");
        displayArray(arr);
    }  
}
