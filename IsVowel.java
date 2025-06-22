import java.util.*;
public class IsVowel
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        char c=sc.next().charAt(0);
        Boolean check=false;
        switch(c)
        {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
            case 'A':
            case 'E':
            case 'I':
            case '0':
            case 'U':
            check=true;
        }
        if(check==true)
        {
            System.out.println("Vowel");
        }
        else
        {
            System.out.println("Not Vowelt");
        }
        sc.close();
    }
}
