package Array;

public class FindMaxMinInArray
{
    public static void main(String args[])
    {
        int[] arr={10,20,300,40,50,30,5,06,5,-292,56,-599};
        int min=arr[0];
        int max=arr[0];
        for(int i=0;i<12;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
            else
            {
                min=arr[i];
            }
        }
        System.out.println("Minimum\t:"+min);
        System.out.println("Maximum\t:"+max);
    }
}