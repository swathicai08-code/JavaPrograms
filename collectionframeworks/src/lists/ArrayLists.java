package lists;
import java.util.*;
public class ArrayLists {
public static void main(String[] args) {
	ArrayList<String> a=new ArrayList<>();
	a.add("Swathi");
	a.add("Madhu");
	a.add("Chinnu");
	a.add("kanna");
	System.out.println("Students "+a);
	a.set(0,"Ashok");
	System.out.println("Students "+a);
	System.out.println(a.get(3));
	a.remove(2);
	System.out.println(a);
	
}
}
