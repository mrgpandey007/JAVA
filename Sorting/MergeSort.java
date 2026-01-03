package Sorting;
public class MergeSort {
    public static void merge(int arr[], int start, int mid, int end) {
        int temp[] = new int[end - start + 1];
        int k = 0, i = start, j = mid + 1;

        while (i <= mid && j <= end) {
            if (arr[i] < arr[j]) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }

        while (i <= mid) temp[k++] = arr[i++];
        while (j <= end) temp[k++] = arr[j++];
        
        for (i = 0; i < temp.length; i++) arr[i+start] = temp[i];
    }

    public static void mergesort(int arr[], int start,int mid, int end) {
        if (start < end) {
            mergesort(arr, start,(start + end) / 2, mid);
            mergesort(arr, mid + 1,(start + end) / 2, end);
            merge(arr, start, (start + end) / 2, end);
        }
    }

    public static void displayArray(int aar[]) {
        for (int i: aar) System.out.print(i + "\t");
    }

    public static void main(String[] args) {
        int arr[] = { 20, 15, 18, 3, 78, 12, 0 };
        System.out.print("Array before sorting\t:");
        displayArray(arr);
        mergesort(arr, 0,(arr.length)/2, arr.length - 1);
        System.out.print("\nArray after sorting\t:");
        displayArray(arr);
    }
}