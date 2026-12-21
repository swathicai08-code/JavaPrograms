package lambdaExpression;

import java.util.*;
import java.util.stream.Collectors;

public class Ex12 {
	public static void main(String[] args) {
		List <Integer> num=Arrays.asList(10,20,30,40,10,25,8);
		String result=num.stream()
		.filter(n->n>=10)
		.map(String::valueOf)
		.collect(Collectors.joining(" "));
		System.out.println(result);
	}
}
