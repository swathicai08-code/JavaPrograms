package linkedList;

import java.util.*;

public class Linkedlist {
	public static void main(String[] args) {
		LinkedList<String> Ll=new LinkedList<>();
		Ll.add("song1");
		Ll.add("song2");
		Ll.addFirst("Fav");
		Ll.addLast("Unfav");
		System.out.println(Ll);
		Ll.removeFirst();
		System.out.println(Ll);
		
		System.out.println(Ll.getFirst());
	}
}
