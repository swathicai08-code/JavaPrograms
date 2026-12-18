package inheritance;
class A{
	void a() {
	System.out.println("Hahaha");
}
}
class B extends A{
	void ab() {
	System.out.println("Hehehe");
}
}
public class Inheritance {
 public static void main(String[] args) {
	 B b=new B();
	 b.ab();
	 b.a();
 }
}
