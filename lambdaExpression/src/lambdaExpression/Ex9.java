package lambdaExpression;
import java.util.function.Consumer;
public class Ex9 {
public static void main(String[] args) {
	Consumer<String> s= name-> System.out.println("Name "+name);
	s.accept("Swathi");
	Consumer<Integer> s1= marks-> System.out.println("Marks "+marks);
	s1.accept(90);
}
}
