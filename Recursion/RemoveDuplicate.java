package Recursion;
public class RemoveDuplicate
{
    public static int index=0;
    public static boolean[] ar=new boolean[26];
    public static void removeDupli(String str)
    {
        System.out.println(str);
        if(index==str.length())
        {
            char chr='a';
            for(int i=0;i<26;i++)
            {
                if(ar[i]==true)
                {
                    System.out.print(chr++);
                }
                else
                {
                    chr++;
                }
            }
            return;
        }
        ar[str.charAt(index)-'a']=true;
        System.out.println((str.charAt(index)-'a'));
        index++;
        removeDupli(str);
    }
    public static void main(String[] args)
    {
        removeDupli("abbbcccddff");
    }
}
