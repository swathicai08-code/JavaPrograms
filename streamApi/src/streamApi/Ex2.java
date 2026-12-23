package streamApi;
import java.util.stream.*;

public class Ex2 {
public static void main(String[] args) {
	Stream.iterate(18,n->n+1)
	.limit(30)
	.forEach(System.out::println);
}
}
