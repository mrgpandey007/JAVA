public class OverRiding
{
    protected void display()
    {
        System.out.println("Parent class with protected access Modifier");
    }
}
class Over extends OverRiding
{
    public void display()
    {
        System.out.println("Chlid class called with Public access modifier");
    }
    public static void main(String[] args) {
        Over ov=new Over();
        ov.display();
        OverRiding o=new OverRiding();
        o.display();
    }
}
