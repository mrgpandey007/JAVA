package Linked_list;
import java.util.*;
public class LinkedList
{
    //creating a node
    class Node
    {
        int data;
        Node next;
        Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    //Main Fuction()
    public static Node head=null;
    public void insertatbegin(int data)
    {
        Node newnode=new Node(data);
        if(head==null)
        {
            head=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
    }
    public void insertatend(int data)
    {
        Node newnode=new Node(data);
        if(head==null)
        {
            head=newnode;
            return;
        }
        Node q=head;
        while(q.next!=null)
        {
            q=q.next;
        }
        q.next=newnode;
    }
    public void displaylist()
    {
        if(head==null)
        {
            System.out.println("List is Empty");
            return;
        }
        Node q=head;
        while(q!=null)
        {
            System.out.print(q.data+"\t");
            q=q.next;
        }
        System.out.println();
        return;
    }
    public void insertatbet(int data,int pos)
    {
        if(pos==1)
        {
            insertatbegin(data);
            return ;
        }
        Node q=head;
        Node newnode=new Node(data);
        while(pos-1>1)
        {
            q=q.next;
            pos--;
        }
        newnode.next=q.next;
        q.next=newnode;

        return;
    }
    public void search(int data)
    {
        Node q=head;
        while(q!=null)
        {
            if(q.data==data)
            {
                System.out.println("Data found in the linked list");
                return;
            }
            q=q.next;
        }
        System.out.println("Data is not found in the linked list");
    }
    public void deleteatbeg()
    {
        if(head==null)
        {
            System.out.println("Linked list is empty");
            return ;
        }
        head=head.next;
    }
    public void deleteatend()
    {
        if(head==null)
        {
            System.out.println("LInked list is empty");
            return ;
        }
        Node q=head;
        while(q.next.next!=null)
        {
            q=q.next;
        }
        q.next=null;
    }
    public void deleteatbet(int pos)
    {
        Node q=head;
        while(pos-1>1)
        {
            pos--;
            q=q.next;
        }
        q.next=q.next.next;
    }
    public void reverse()
    {
        Node current=head;
        Node pre=null;
        Node next=null;
        while(current!=null)
        {
            next=current.next;
            current.next=pre;
            pre=current;
            current=next;
        }
        head=pre;
        return;
    }
    public static void main(String[] args)
    {
        LinkedList List=new LinkedList();
        int ch;
        Scanner sc=new Scanner(System.in);
        sc.close();
        while(true)
        {
            System.out.print("Enter Your Choice\nEnter->1.Create a Linked List\nEnter->2.Insert at begining\nEnter->3.Insert at end\nEnter->4.Insert at between\nEnter->5.Delete at begining\nEnter->6.Delete at end\nEnter->7.Delete at between\nEnter->8.Search\nEnter->9.Display\nEnter->10.Reverse\nEnter->0.Exit\t:");
            ch=sc.nextInt();
            switch(ch)
            {
                case 0:
                {
                    return;
                }
                case 1:
                {
                    int size;
                    System.out.print("\nEnter Size\t:");
                    size=sc.nextInt();
                    while(size>0)
                    {
                        System.out.print("Enter Data\t:");
                        List.insertatend(sc.nextInt());
                        size--;
                    }
                    List.displaylist();
                    break;
                }
                case 2:
                {
                    System.out.print("Enter Data\t:");
                    List.insertatbegin(sc.nextInt());
                    List.displaylist();
                    break;
                }
                case 3:
                {
                    System.out.print("Enter Data\t:");
                    List.insertatend(sc.nextInt());
                    List.displaylist();
                    break;
                }
                case 4:
                {
                    System.out.println("Enter Position\t:");
                    int pos=sc.nextInt();
                    System.out.print("Enter Data\t:");
                    List.insertatbet(sc.nextInt(), pos);
                    List.displaylist();
                    break;
                }
                case 5:
                {
                    List.deleteatbeg();
                    List.displaylist();
                    break;
                }
                case 6:
                {
                    List.deleteatend();
                    List.displaylist();
                    break;
                }
                case 7:
                {
                    System.out.println("Enter Position\t:");
                    List.deleteatbet(sc.nextInt());
                    List.displaylist();
                    break;
                }
                case 8:
                {
                    System.out.println("Enter what you want to search\t:");
                    List.search(sc.nextInt());
                    break;
                }
                case 9:
                {
                    List.displaylist();
                    break;
                }
                case 10:
                {
                    List.reverse();
                    List.displaylist();
                    break;
                }
                default:
                {
                    System.out.println("INVALID NUMBER\n\n");
                }
            }
            System.out.println("\n\n");  
        }
        
    }
}