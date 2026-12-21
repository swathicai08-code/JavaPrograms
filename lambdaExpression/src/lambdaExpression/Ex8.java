package lambdaExpression;
import java.util.function.Function;
public class Ex8 {
public static void main(String[] args) {
	Function<Integer,Integer> f1=m->m+1;
	Function<Integer,Integer> f2=m->m*m;
	System.out.println(f1.andThen(f2).apply(2));
	System.out.println(f1.compose(f2).apply(4));
	
}
}
