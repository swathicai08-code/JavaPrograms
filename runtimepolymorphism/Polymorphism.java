package runtimepolymorphism;
class Animal{
	void sound() {
		System.out.println("makes sounds");
	}

}
class Dog extends Animal{
	void sound() {
		System.out.println("Dog barks");
	}
}
class Goat extends Animal{
	void sound() {
		System.out.println("Goat me me");
	}
}
public class Polymorphism {
 public static void main(String[] args) {
	Animal a;
	a= new Dog();
	a.sound();
	a=new Goat();
	a.sound();
	a=new Animal();
	a.sound();
}
}
