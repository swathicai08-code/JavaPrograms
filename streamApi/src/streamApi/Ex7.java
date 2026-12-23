package streamApi;

import java.util.Arrays;
import java.util.List;

public class Ex7 {
	public static void main(String[] args) {
		List <Integer> num=Arrays.asList(10,2,5,15,20,25);
		int min=num.stream()
		.min(Integer::compareTo)
		.orElseThrow();
		System.out.println(min);
		
		int max=num.stream()
				.max(Integer::compareTo)
				.orElseThrow();
				System.out.println(max);
				
	}
}
