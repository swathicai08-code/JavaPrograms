package lambdaExpression;
import java.util.function.Supplier;
import java.util.Random;

public class Ex10 {
public static void main(String[] args) {
	Supplier<Integer> random=()-> new Random().nextInt(1000);
	System.out.println( random.get());
}
}
