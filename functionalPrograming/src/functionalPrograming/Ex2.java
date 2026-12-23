package functionalPrograming;
import java.util.function.*;
public class Ex2 {
static void display(String name) {
	System.out.println(name);
}
public static void main(String[] args) {
	Consumer<String> c=Ex2::display;
	c.accept("jva");
}
}
