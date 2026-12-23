package streamApi;

import java.util.Arrays;
import java.util.List;

public class Ex5 {
	public static void main(String[] args) {
		

		List<String> nums=Arrays.asList("java","learning","through","training","java","learning");
		nums.stream()
		.distinct()
		.forEach(System.out::println);
}
}
