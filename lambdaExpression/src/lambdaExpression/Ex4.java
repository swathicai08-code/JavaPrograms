package lambdaExpression;
//@FunctionalInterface
interface Messages{
	void display();
}
//public class Ex4 {
//public static void main(String[] args) {
//	Messages m=new Messages() {
//		public void display(){
//			System.out.println("hi");
//		}
//	};
//	m.display();
//}
//}
public class Ex4{
	public static void main(String[] args) {
		Messages m= ()->{
			System.out.println("Hi");
		};
		m.display();
	}
}