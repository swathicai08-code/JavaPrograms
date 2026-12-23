package exceptionHandling;

public class FinallyKeyword {
public static void main(String[] args) {
	try {
		int res=10/0;
		System.out.println(res);
	}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
//	finally {
//		System.out.println("code completed");
//	}
	System.out.println("hello");
}
}
