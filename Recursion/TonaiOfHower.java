package Recursion;
public class TonaiOfHower
{
    public static void produre(int n_disk,String s,String t,String d)
    {
        if(n_disk>0)
        {
            produre(n_disk-1,s,d,t);
            System.out.println("Move disk "+n_disk+" from "+s+" to "+d);
            produre(n_disk-1,t,s,d);
        }
    }
    public static void main(String[] args)
    {
        produre(32,"S","T","D");
    }
}