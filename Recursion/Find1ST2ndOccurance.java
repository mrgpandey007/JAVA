package Recursion;
public class Find1ST2ndOccurance
{
    public static int First=-1;
    public static int Last=-1;
    public static void find(String str,char e,int index)
    {
        if(index==str.length())
        {
            System.out.println("First="+First);
            System.out.println("Last="+Last);
            return ;
        }
        char oc=str.charAt(index);
        if(oc==e)
        {
            if(First==-1)
            {
                Last=++First;  
            }
            else
            {
                Last++;
            }
        }
        find(str, e, index+1);
    }
    public static void main(String[] args)
    {
        find("Gaautam", 'u', 0);
    }
}