package lambdaExpression;

import java.util.stream.Stream;

public class Ex13 {
public static void main(String[] args) {
	Stream<String> s=Stream.of("java","react","flutter");
	s.forEach(System.out::println);
}
}
