package lambdaExpression;
import java.util.*;
public class Ex11 {
public static void main(String[] args) {
	List <Integer> num=Arrays.asList(10,20,30,40,10,25,8);
	num.stream()
	.filter(n->n>=10)
	.forEach(System.out::println);
}
}
