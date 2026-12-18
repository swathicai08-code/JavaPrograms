package hirarchical;

class Animal {
	int legs = 4;
	String color = "black";

	void dis() {
		System.out.println("legs" + legs);
		System.out.println("color:" + color);
	}
}

class Dog extends Animal {
	void show() {
		System.out.println("Dog class");
	}
}

class Cat extends Animal {
	void show1() {
		System.out.println("Cat class");
	}
}

public class Hirarchical {
	public static void main(String[] args) {
		Dog d = new Dog();
		d.dis();
		Cat c = new Cat();
		c.dis();
	}
}
