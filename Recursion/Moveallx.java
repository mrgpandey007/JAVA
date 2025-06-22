package Recursion;
public class Moveallx
{
    public static int index=0;
    public static int count=0;
    public static String moveChar(String str,char type, String newS )
    {
        if(index==str.length())
        {
            while(count>0)
            {
                newS+=type;
                count--;
            }
            return newS;
        }
        if(str.charAt(index)==type)
        {
            count++;
        }
        else
        {
            newS+=str.charAt(index);
        }
        index++;
        return moveChar(str, type, newS);
    }
    public static void main(String[] args)
    {
        System.out.println(moveChar("axbcxxd", 'x', ""));
    }
}
