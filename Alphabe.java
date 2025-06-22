import java.util.Arrays;
import java.util.Scanner;

public class Alphabe{
    public static void main(String[] args) {
        String s="hello";
        String s1="Hello";
        System.out.println(s1.equalsIgnoreCase(s));
        System.out.println(s.compareToIgnoreCase(s1));
        System.out.println(s.length());
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String input = scanner.nextLine();
        scanner.close();

        char[] charArray = input.toCharArray();
        Arrays.sort(charArray);

        System.out.println("Alphabetical Order: " + new String(charArray));
    }
}

