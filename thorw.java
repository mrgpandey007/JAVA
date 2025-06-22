public class thorw 
{
    public static void main(String[] args) {
        try
        {
            int a=03;
            int b=222;
            int result;
            if(a==1)
            {
            }
            else
            {
                result=b/a;
                System.out.println(result);
            }
        }
        finally{
         System.out.println("Done...!");
        }
        System.out.println("hello from main");
    }
}
