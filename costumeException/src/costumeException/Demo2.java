package costumeException;
class InvalidAgeException extends RuntimeException{
	InvalidAgeException(String message){
	super(message);
}
}
public class Demo2 {
static void checkAge(int age) {
	if(age<18) {
		throw new InvalidAgeException("Age is not valid");
	}
	System.out.println("Registration completed");
}
public static void main(String[] args) {
	try {
		checkAge(15);
	}
	catch(InvalidAgeException e) {
		System.out.println(e.toString());
		System.out.println(e.getMessage());
	}
	int a=10;
	System.out.println(a);
}

}
