package generic;

public class GenericMethod {
	public static<T> void printArray(T[] arr) {
		for(T value:arr) {
			System.out.println(value);
		}
	}
	public static void main(String[] args) {
		Integer[] number = {10,20,30};
		System.out.println(number);
		printArray(number);
		String[] charac= {"swathi","faru","aswitha"};
		System.out.println(charac);
		printArray(charac);
	}
}
