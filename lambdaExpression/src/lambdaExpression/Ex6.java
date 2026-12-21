package lambdaExpression;

import java.util.function.Predicate;

public class Ex6 {
public static void main(String[] args) {
	Predicate<Integer> p1=m->m>10;
	Predicate<Integer> p2=m->m<50;
	System.out.println(p1.and(p2).test(25));
	System.out.println(p1.or(p2).test(20));
	System.out.println(p1.negate().test(90));
}
}
