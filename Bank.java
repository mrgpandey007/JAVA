import java.util.*;
public class Bank
{
    int member=0;
    long ac=100230700033L;
    long[] account_number=new long[member];
    String[] name=new String[member];
    double[] account_balence=new double[member];
    long[] phone_number=new long[member];
    public void insert_member(String name,long phone_no)
    {
        this.account_number[member]=ac++;
        this.name[member]=name;
        this.account_balence[member]=0;
        this.phone_number[member]=phone_no;
        member++;
        System.out.println("Member Added Sucessfully");
    }
    public void delete_member(long account_no)
    {
        int i;
        for(i=0;i<member;i++)
        {
            if(account_number[i]==account_no)
            {
                break;
            }
        }
        for(int j=i;j<member-1;j++)
        {
            account_balence[j]=account_balence[j+1];
            account_number[j]=account_number[j+1]; 
            name[j]=name[j+1];
            phone_number[member]=phone_number[j+1];
        }
        member--;
        System.out.println("Member deleted Sucessfully");
    }
    public void getdetail(long account_no)
    {
        for(int i=0;i<member;i++)
        {
            if(account_number[i]==account_no)
            {
                System.out.println("Account Number\t:"+account_number[i]); 
                System.out.println("Member Name\t:"+name[i]);
                System.out.println("Account Balence\t:"+account_balence[i]);
                System.out.println("Phone Number\t:"+phone_number[i]);
                break;
            }
        }
    }
    public void deposit(long account_no,int money)
    {
        for(int i=0;i<member;i++)
        {
            if(account_number[i]==account_no)
            {
                account_balence[i]+=money;
                System.out.println("Money Doposit Sucessfully");
                System.out.println("Total Balence\t:"+account_balence[i]);
                break;
            }
        }
    }
    public void Withdraw(long account_no,int money)
    {
        for(int i=0;i<member;i++)
        {
            if(account_number[i]==account_no)
            {
                if(money==0||money>account_balence[i])
                {
                    System.out.println("You have not much amount to withdraw..!");
                    System.out.println("Total Balence\t:"+account_balence[i]);
                    break;
                }
                else
                {
                    account_balence[i]-=money;
                    break;
                }
            }
        }
    }
}
class Company
{
    //Let's suppose we have to create a bank account for each Employees of the Company
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Number of Employees\t:");
        int n=input.nextInt();
        Bank b=new Bank();
        String name;
        long ac;
        for(int i=0;i<n;i++)
        {
            System.out.print("Enter Name\t:");
            name=input.nextLine();
            System.out.print("Enter Phone Number\t:");
            b.insert_member(name, input.nextLong());
            System.out.println("Your Bank Account Number\t:"+b.account_number[b.member]);
        }
        System.out.println("What you want to do?\n1.Insert Member\n2.Delete Member\n3.Get Detail of A Member\n4.Deposit\n5.Withdraw\n6.Get Total Member\n7Exit:\t");
        int ch=input.nextInt();
        switch (ch) {
            case 1:
                System.out.print("Enter Name\t:");
                name=input.next();
                System.out.print("Enter Phone Number\t:");
                b.insert_member(name, input.nextLong());
                break;
            case 2:
                System.out.println("Enter Account Number\t:");
                b.delete_member(input.nextLong());
                break;
            case 3:
                System.out.println("Enter Account Number\t:");
                b.getdetail(input.nextLong());
                break;
            case 4:
                System.out.println("Enter Account Number\t:");
                ac=input.nextLong();
                System.out.println("Enter Deposit Money\t:");
                b.deposit(ac,input.nextInt());
                break;
            case 5:
                System.out.println("Enter Account Number\t:");
                ac=input.nextLong();
                System.out.println("Enter Deposit Money\t:");
                b.Withdraw(ac,input.nextInt());
                break;
            case 6:
                System.out.println("Total Member "+b.member);
                break;
            case 7:
            input.close();
                return;
            default:
                System.out.println("ERROR 404....!\nInvalid Choice Try Again");
                break;
        }
        input.close();
    }
}