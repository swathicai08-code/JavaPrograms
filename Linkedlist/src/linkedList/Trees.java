package linkedList;
import java.util.*;

public class Trees{
	public static void main(String[] args) {
TreeSet<Integer> marks=new TreeSet<>();
marks.add(40);
marks.add(80);
marks.add(40);
marks.add(50);
marks.add(0);
marks.add(90);
System.out.println(marks.first());
System.out.println(marks.last());
System.out.println(marks.higher(10));
for(Integer a:marks) {
	System.out.println(a);
}
	}
}
