package linkedList;
import java.util.*;
public class Linkedhashmap {
public static void main(String[] args) {
	LinkedHashMap<Integer,String> hash=new LinkedHashMap<>();
	hash.put(8,"swathi");
	hash.put(27,"Madhu");
	hash.put(18,"Ashok");
	hash.put(26,"Ammu");
	hash.put(25,"Babu");
	System.out.println(hash);
//	System.out.println(hash.contains());
	System.out.println(hash.containsKey(10));
	System.out.println(hash.containsValue("Ashok"));
	System.out.println(hash.size());
	hash.remove(25,"babu");
	System.out.println(hash.remove(25));
	System.out.println(hash.replace(26, "Ammu", "Burri"));
	System.out.println(hash);
	System.out.println(hash.getOrDefault(26, "rachu"));
	System.out.println(hash);
	
	for(Map.Entry<Integer,String> entry : hash.entrySet()) {
		System.out.println(entry.getKey()+entry.getValue());
	}
	
}

}
