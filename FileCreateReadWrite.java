import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileCreateReadWrite
{
    public static void main(String[] args)
    {
        //Creating a file
        try {
            File myFile = new File("Hello.txt");
            if (myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
                System.out.println("Parent Filename\t:"+myFile.getParent());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while creating the file.");
            e.printStackTrace();
        }
        //Writing in a file
        try
        {
            FileWriter writer=new FileWriter("Hello.txt");
            Scanner input=new Scanner(System.in);
            System.out.println("Enter What you want to write\t:");
            writer.write(input.nextLine());
            writer.close();
            input.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        finally
        {
            System.out.println("Data Inserted");
        }
        try
        {
            FileReader reader=new FileReader("Hello.txt");
            int character;
            while((character=reader.read())!=-1)
            {
                System.out.print((char)character);
            }
            reader.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        finally
        {
            System.out.println("Data Readed!!!");
        }
    }
}
