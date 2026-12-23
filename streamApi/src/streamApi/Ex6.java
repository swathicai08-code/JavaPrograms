package streamApi;
import java.util.*;

public class Ex6 {
public static void main(String[] args) {
	List <Integer> num=Arrays.asList(10,2,5,15,20,25);
	System.out.println("sorted list");
	num.stream()
	.sorted()
	.forEach(System.out::println);
	System.out.println("Reverse Order");
	num.stream()
	.sorted(Comparator.reverseOrder())
	.forEach(System.out::println);
	
}
}
