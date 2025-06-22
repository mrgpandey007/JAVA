public class Sorting
{
    public static void selection_sort(int[] arr)
    {
        int j,temp,min;
        for(int i=0;i<arr.length-1;i++)
        {
            min=i;
            for(j=i;j<arr.length;j++)
            {
                if(arr[j]<arr[min])
                {
                    min=j;
                }
            }
            temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
    }
    public static void bubble_sort(int[] arr)
    {
        for(int i=0;i<arr.length-1;i++)
        {
        for(int j=0;j<arr.length-i-1;j++)
        {
            if(arr[j]>arr[j+1])
            {
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
        }
    }
    public static void insertation_sort(int[] arr)
    {
        int j,min;
        for(int i=0;i<arr.length;i++)
        {
            min=arr[i];
            j=i-1;
            while(j>=0&&arr[j]>min)
            {
                arr[j+1]=arr[j--];
            }
            arr[++j]=min;
        }
    }
    public static void merge_array(int[] arr,int start,int end)
    {
        int mid=(start+end)/2;
        int k=start,j=mid+1,i=start;
        int temp[]=new int[end+1];
        while(i<=mid&&j<=end)
        {
            if(arr[i]<arr[j])
            {
                temp[k++]=arr[i++];
            }
            else
            {
                temp[k++]=arr[j++];
            }
        }
        while(i<=mid)
        {
            temp[k++]=arr[i++];
        }
        while(j<=end)
        {
            temp[k++]=arr[j++];
        }
        for(int ii=start;ii<=end;ii++)
        {
            arr[ii]=temp[ii];
        }
    }
    public static void merge_sort(int[] arr,int start,int end)
    {
        if(start<end)
        {
            int mid=(start+end)/2;
            merge_sort(arr, start, mid);
            merge_sort(arr, mid+1, end);
            merge_array(arr, start, end);
        }
    }
    public static void main(String[] args)
    {
        int[] arr={10,25,6,1,23,4,5,7,0,22};
        System.out.println("Before\t:");
        for(int x:arr)
        {
            System.out.print(x+"\t");
        }
        System.out.println();
        merge_sort(arr,0,arr.length-1);
        System.out.println("After\t");
        for(int x:arr)
        {
            System.out.print(x+"\t");
        }
        System.out.println();
    }    
} 