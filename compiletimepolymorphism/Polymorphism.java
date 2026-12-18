package compiletimepolymorphism;
 class Cal{
	 void add(int a) {
		 
		 System.out.println(a);
	 }
	 void add(int a,float b) {
		 System.out.println(a+b);
	 }
	 void add(int a,float b,String c) {
		 System.out.println(a+b+c);
	 }
 }
public class Polymorphism {
public static void main(String[] args) {
	Cal c=new Cal();
	c.add(10);
	c.add(10,2.3f);
	c.add(10,30.4f,"swathi");
}
}
