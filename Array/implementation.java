package Array;
import java.util.Scanner;
public class implementation
{
    public static int size;
    public static void insertAtBegin(int array[],int data)
    {
        size++;
        for(int i=size-1;i>0;i--)
        {
            array[i]=array[i-1];
        }
        array[0]=data;
        System.out.println("ELEMENT INSERTED...!");
    }
    public static void insertAtLast(int array[],int data)
    {
        size++;
        array[size-1]=data;
    }
    public static void insertAtRandom(int array[],int data,int pos)
    {
        return ;
    }    
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Size of Array\t:");
        size=scan.nextInt();
        int array[]=new int[size];
        int ch;
        while(true)
        {
            System.out.println("Enter Any Choice\n");
            System.out.println("Enter 1->Insert at last");
            System.out.println("Enter 2->Insert at beginning");
            System.out.println("Enter 3->Insert at between");
            System.out.println("Enter 4->Delete at last");
            System.out.println("Enter 5->Delete at begining");
            System.out.println("Enter 6->Delete at between");
            System.out.println("Enter 7->Search");
            System.out.println("Enter 8->Traverse");
            ch=scan.nextInt();
            switch(ch)
            {
                case '1':
                {
                    System.out.println("Enter data\t:");
                    int data=scan.nextInt();
                    insertAtLast(array,data);
                    break;
                }
                case 2:
                {
                    System.out.println("Enter data\t:");
                    int data=scan.nextInt();
                    insertAtBegin(array,data);
                    break;
                }
                case 3:
                {
                    System.out.println("Enter data\t:");
                    int data=scan.nextInt();
                    System.out.println("Enter Position\t:");
                    int pos=scan.nextInt();
                    insertAtRandom(array,data,pos);
                    break;
                }
                case 4:
                {
                    deleteAtLast(array);
                    break;
                }
                case 5:
                {
                    deleteAtBegin(array);
                    break;
                }
                case 6:
                {
                    System.out.println("Enter Data to be deleted\t:");
                    int data=scan.nextInt();
                    int pos=search(array,data);
                    deleteAtRandom(array,pos);
                    break;
                }
                case 7:
                {
                    System.out.println("Enter element to be searched\t:");
                    int key=scan.nextInt();
                    search(array,key);
                    break;
                }
                case 8:
                {
                    traverse(array);
                    break;
                }
                default:
                {
                    System.out.println("Enter Right Keyword\n\n");
                }
            }
        }
    }
}