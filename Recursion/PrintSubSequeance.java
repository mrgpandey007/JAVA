package Recursion;
public class PrintSubSequeance
{
    public static void printsq(String str,int index,String newS)
    {
        if(index==str.length())
        {
            System.out.println(newS);
            return;
        }
        char chr=str.charAt(index);
        printsq(str, index+1, newS+chr);
        printsq(str, index+1, newS);
    }
    public static void main(String[] args)
    {
        printsq("Gautam",0,"");
    }
}