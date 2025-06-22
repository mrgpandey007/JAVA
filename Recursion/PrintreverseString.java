package Recursion;
public class PrintreverseString
{
        public static void reverseS(String string)
        {
            if (string.length()>=1)
            {
                System.out.print(string.charAt(string.length()-1)+"");
                reverseS(string.substring(0,string.length()-1));
            }
        }
        public static void main(String[] args)
        {
            reverseS("GAUTAM PANDEY");
        }
}