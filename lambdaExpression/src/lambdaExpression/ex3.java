package lambdaExpression;
interface Message{
	int mul(Integer a,Integer b);
}
public class ex3 {
public static void main(String[] args) {
	Message m=(a,b)-> a*b;
	System.out.println(m.mul(3, 4));
}
}
