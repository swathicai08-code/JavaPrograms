package exceptionHandling;

public class ArthmaticException {
public static void main(String[] args) {
	try {
		int a=10;
		int b=10;
		int res=a/b;
		System.out.println(res);
	}
	catch(Exception e) {
		System.out.println("can't divide");
		System.out.println(e.getMessage());
	}
}
}
