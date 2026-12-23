package superkeyword;
class P{
	int num=100;
	void dis() {
System.out.println("parent class: "+num);
	}
}
class C extends P{
	int num=200;
	void show() {
		System.out.println(super.num);
		super.dis();
		System.out.println(num);
	}
}
public class Super {
 public static void main(String[] args) {
	 C child =new C();
	 child.show();
	 
 }
}
