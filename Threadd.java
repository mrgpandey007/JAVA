public class Threadd extends Thread
{
    @Override
    public void run()
    {
        Thread.currentThread().setPriority(45);
        int i=Thread.currentThread().getPriority();
        System.out.println("Child thread Priority: "+i);
    }
    public static void main(String[] args)
    {
        int i= Thread.currentThread().getPriority();
        System.out.println("Parent  Priority: "+i);
        Threadd t=new Threadd();
        t.start();
    }
}