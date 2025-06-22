package Sorting;

public class BubbleSort
{
    public static void bubbleSort(int arr[],int size)
    {
        int temp,j=0;
        for(int i=0;i<size-1;i++)
        {
            for(j=0;j<size-1-i;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }      
            }
        }
    }
    public static void displayArray(int aar[],int size)
    {
        for(int i=0;i<6;i++)
        {
            System.out.print(aar[i]+"\t");
        }
        System.out.println();
    }
    public static void main(String[] args)
    {
        int arr[]={20,15,18,3,78,12};
        System.out.print("Array before sorting\t:");
        displayArray(arr, 6);
        bubbleSort(arr, 6);
        System.out.print("Array after sorting\t:");
        displayArray(arr, 6);
    }   
}