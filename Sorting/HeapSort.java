package Sorting;
public class HeapSort
{
    public static void maxheap(int arr[],int n,int i)
    {
        int largest=i;
        int r=2*i+2;
        int l=2*i+1;
        if(l<n && arr[l] > arr[largest])
        {
            largest=l;
        }
        if(r<n && arr[r] > arr[largest])
        {
            largest=r;
        }
        if(largest!=i)
        {
            int temp=arr[largest];
            arr[largest]=arr[i];
            arr[i]=temp;
            maxheap(arr,n,largest);
        }
    }
    public static void heapsort(int[] arr,int n)
    {
        for(int i=n/2;i>=0;i--)
        {
            maxheap(arr, n, i);
        }
        for(int i=n-1;i>=1;i--)
        {
            int temp=arr[i];
            arr[i]=arr[0];
            arr[0]=temp;
            maxheap(arr, i, 0);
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
        heapsort(arr,arr.length);
        System.out.print("Array after sorting\t:");
        displayArray(arr);
    }
}
