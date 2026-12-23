package exceptionHandling;
import java.io.*;

public class IoException {
public static void main(String[] args) {
	try {
		FileReader file=new FileReader("Student.txt");
		System.out.println("file opened");
		file.close();
	}
	catch(IOException e) {
		System.out.println(e.getMessage());
	}
}
}
