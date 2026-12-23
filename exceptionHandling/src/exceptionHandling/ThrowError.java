package exceptionHandling;

public class ThrowError {
public static void main(String[] args) {
	int age=18;
	if(age<18) {
		
		throw new ArithmeticException("Not Eligible");
	}
	System.out.println("Eligible");
}
}
