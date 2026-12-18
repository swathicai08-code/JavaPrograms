package Abstract;
abstract class Animal{
	abstract void eat();
}
class Dog extends Animal{
	void eat() {
		System.out.println("eats NV");
	}
}
class Cat extends Animal{
	void eat() {
		System.out.println("eats veg");
	}
}
public class MAin {
public static void main(String[] args) {
	Dog d=new Dog();
	d.eat();
	Cat c=new Cat();
	c.eat();
}
}
