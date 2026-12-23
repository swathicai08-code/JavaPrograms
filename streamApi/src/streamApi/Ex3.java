package streamApi;
import java.util.*;
//import java.util.stream.*;
public class Ex3 {
	public static void main(String[] args){
List <Integer> num=Arrays.asList(10,2,5,15,20,25);
num.stream()
.filter(n->n%2==0)
.forEach(System.out::println);
}
}