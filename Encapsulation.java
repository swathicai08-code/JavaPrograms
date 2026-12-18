package encapsulations;
class Demo{
	private String name;
	private int age;
	private int USN;
	void setname(String name,int age,int USN) {
		this.name=name;
		this.age=age;
		this.USN=USN;
	}
	String getname() {
		return name;
	}
	int getage() {
		return age;
	}
	int getUSN() {
		return USN;
	}
}
public class Encapsulation {
	public static void main(String[] args) {
	Demo d=new Demo();
	d.setname("swathi",20,19);
	String p=d.getname();
	int a=d.getage();
	int s=d.getUSN();
	System.out.println(p);
	System.out.println(a);
	System.out.println(s);
	
}
}
