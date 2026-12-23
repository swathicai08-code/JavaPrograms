package lists;
import java.util.*;
public class Linkedlist {
public static void main(String[] args) {
	LinkedList<String> Ll=new LinkedList<>();
	Ll.add("Ashok");
	Ll.add("Mangathayaru");
	Ll.add("Srinivasa roa");
	System.out.println(Ll);
	Ll.addFirst("Swathi");
	Ll.addLast("Ammu");
	Ll.addLast("Babu");
	System.out.println(Ll);
	System.out.println( Ll.peek());
	System.out.println(Ll.poll());
	System.out.println(Ll);
}
		
}
