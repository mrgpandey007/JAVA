package AWT;
import java.awt.*;
public class First extends Frame{
    First()
    {
        Frame f=new Frame();
        Button b=new Button("Yahan maar unli");
        f.setBounds(50, 60, 70, 80);
        f.setSize(200,200);
        f.setVisible(true);
        f.setLayout(null);
        f.add(b);
    }
    public static void main(String[] args) {
        First awt=new First();
    }
}
