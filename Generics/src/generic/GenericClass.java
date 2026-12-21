package generic;
class Box<T>{
	private T value ;
	public void setValue(T value) {
		this.value = value;
	}
	public T getValue() {
		return value;
	}
}
public class GenericClass {
public static void main(String[] args) {
	Box<Integer> b1=new Box<>();
	b1.setValue(100);
	System.out.println(b1.getValue());
	Box<String> b2=new Box<>();
	b2.setValue("Swathi");
	System.out.println(b2.getValue());
}
}
