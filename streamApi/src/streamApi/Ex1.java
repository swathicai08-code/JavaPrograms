package streamApi;
import java.util.stream.*;

public class Ex1 {
public static void main(String[] args) {
	Stream.generate(()->"swathi")
	.limit(5)
	.forEach(System.out::println);
}
}
