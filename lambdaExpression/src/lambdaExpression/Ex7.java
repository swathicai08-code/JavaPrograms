package lambdaExpression;
import java.util.function.*;
public class Ex7 {
public static void main(String[] args) {
	Function <Integer,Integer> p1=m->m*m;
	System.out.println(p1.apply(2));
	Function <String,String> p2 =n->n+n;
	System.out.println(p2.apply("Swathi"));
}
}
