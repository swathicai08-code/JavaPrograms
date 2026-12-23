package streamApi;
import java.util.*;
public class Ex4 {
	public static void main(String[] args) {
		

List<String> nums=Arrays.asList("java","learning","through","training");
nums.stream()
.map(String::toUpperCase)
.forEach(System.out::println);
//.map(String::toLowerCase)
//.forEach(System.out::println);

}
}