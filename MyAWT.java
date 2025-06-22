import java.awt.*;
import java.awt.event.*;
public class MyAWT
{
    public static void main(String[] args)
    {
        Frame frame= new Frame("MyAWT Example");
        Label label=new Label("Enter Your Name\t:");
        TextField textField=new TextField(20);
        Button button=new Button("Submit");
        frame.add(label);
        frame.add(textField);
        frame.add(button);
        frame.setLayout(new FlowLayout());
        frame.setSize(300, 200);
        button.addActionListener(e->{
            String name=textField.getText();
            frame.setTitle("Hello "+name);
        });
        frame.addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }});
        frame.setVisible(true);
    }
}
