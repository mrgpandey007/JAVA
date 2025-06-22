import java.util.LinkedList;

public class Linkdc{
    public static void main(String[] args) {
        // Create a LinkedList
        LinkedList<String>myList = new LinkedList<>();

        // Add elements to the LinkedList
        myList.add("apple");
        myList.add("banana");
        myList.add("cherry");
        myList.add("date");

        // Print the LinkedList
        System.out.println("Original LinkedList: " + myList);

        // Get the element at index 2
        String elementAtIndex2 = myList.get(2);
        System.out.println("Element at index 2: " + elementAtIndex2);

        // Clear the LinkedList
        myList.clear();

        // Print the LinkedList after clearing
        System.out.println("LinkedList after clearing: " + myList);
    }
}