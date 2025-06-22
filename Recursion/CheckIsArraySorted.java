package Recursion;
public class CheckIsArraySorted
{
    public static void checksorted(int[] arr,int size)
    {
        if(size==1)
        {
            System.out.println("Array is sorted");
            return;
        }
        else
        {
            if(arr[size-1]<=arr[size-2])
            {
                System.out.println("Array is not sorted");
                return;
            }
            else
            {
                checksorted(arr, size-1);
            }
        }
    }
    public static void main(String args[])
    {
        int[] arr={1,2,3,3,4,5};
        checksorted(arr, arr.length);
    }
}