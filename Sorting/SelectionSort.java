package Sorting;

public class SelectionSort
{
    public static void selectionSort(int ar[])
    {
        int min,temp;
        for(int i=0;i<ar.length;i++)
        {
            min=i;
            for(int j=i+1;j<ar.length;j++)
            {
                if(ar[min] > ar[j])
                {
                    min=j;
                }
            }
            if(min!=i)
            {
                temp=ar[min];
                ar[min]=ar[i];
                ar[i]=temp;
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
        selectionSort(arr);
        System.out.print("Array after sorting\t:");
        displayArray(arr);
    } 
}