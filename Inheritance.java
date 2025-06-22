class A
{
    void show()
    {
        System.out.println("A called");
    }
}
class B extends A{
    
    void show()
    {
        super.show();
        System.out.println("b called");
    }
}
class C extends A{
    void show()
    {
        super.show();
        System.out.println("C called");
    }
}
public class Inheritance {
    public static void main(String[] args) {
        C c=new C();
        c.show();
    }
}