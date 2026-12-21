package lambdaExpression;
interface Box{
	void pack(Integer i,String s);
}
public class Ex2 {
public static void main(String[] args) {
	Box m=(i,s)->{
		System.out.println("Hello "+i+" "+s);
	};
	m.pack(2,"Java");
}
}
