class HelloWorld
{
    public static void main(String args[])
    {
        int i=0;
        while (i<=10)
        {
            System.out.print(i+"\t:");
            System.out.println("Hello World");
            i++;
        }
        /*han bhai kya hoga isme pata hai kuch tujhe??? */
        System.out.println("Using do while");
        i=0;
        do
        {
            System.out.println((i++)+"\t:Hello World");
        }while(i<=10);
    }
}