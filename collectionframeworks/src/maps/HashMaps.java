package maps;
import java.util.*;
public class HashMaps {
public static void main(String[] args) {
	Map<Integer,String> m=new HashMap<>();
	m.put(101,"Swathi");
	m.put(102,"Madhu");
	m.put(103,"Ashok");
	System.out.println(m.get(101));
	System.out.println(m.containsKey(104));
	System.out.println(m.containsValue("Ashok"));
	System.out.println(m.size());
//	System.out.println(m.remove("Madhu"));
}
}
