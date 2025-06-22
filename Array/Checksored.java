package Array;
public class Checksored
{
    public static void main(String args[])
    {
        int[] arr1={10,20,30,40,50,60,70,80,90,100};
        int[] arr2={103,120,03,430,502,260,170,380,90,100};
        int flag=0;
        for(int i=0;i<9;i++)
        {
            if(arr2[i]>arr2[i+1])
            {
                flag=1;
                break;
            }
        }
        if(flag==1)
        {
            System.out.println("Array 2 is not sorted array");
        }
        else
        {
            System.out.println("Array 2 is sorted array");
        }
        flag=0;
        for(int i=0;i<9;i++)
        {
            if(arr1[i]>arr1[i+1])
            {
                flag=1;
                break;
            }
        }
        if(flag==1)
        {
            System.out.println("Array 1 is not sorted array");
        }
        else
        {
            System.out.println("Array 1 is sorted array");
        }
    }
}