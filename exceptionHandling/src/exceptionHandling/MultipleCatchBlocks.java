package exceptionHandling;

public class MultipleCatchBlocks {
public static void main(String[] args) {
	try {
		int a=10/0;
		int arr[]= {10,20,30,40};
		System.out.println("arr: "+arr[5]);
	}
	catch(ArithmeticException e) {
		System.out.println("Arithmetic excptioon");
	}
	catch(IndexOutOfBoundsException e) {
		System.out.println("Index not there");
	}
	catch(Exception e) {
		System.out.println("General error");
	}
}
}
