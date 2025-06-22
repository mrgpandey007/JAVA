class Box
{
    int volume(int l,int b, int h)
    {
        return l*b*h;
    }
}
public class Boxes
{
    public static void main (String args[])
    {
        Box box1=new Box();
        System.out.println("Volumne of a box=\t"+box1.volume(2,3,4));
    }
}