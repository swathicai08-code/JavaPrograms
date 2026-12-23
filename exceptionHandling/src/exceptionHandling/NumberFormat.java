package exceptionHandling;

public class NumberFormat {
public static void main(String[] args) {
	String value="ABC";
	try {
		int number=Integer.parseInt(value);
	}
	catch(NumberFormatException e) {
		System.out.println(e.getMessage());
	}
}
}
