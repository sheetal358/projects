package Coding2026;

import java.util.LinkedList;

public class ReverseALinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> li = new LinkedList<>();
		LinkedList<Integer> li1 = new LinkedList<>();

		
		li.add(1);
		li.add(2);
		li.add(3);
		
		System.out.println(li);
		
		li.descendingIterator().forEachRemaining(li1::add);
		
		System.out.println(li1);


	}

}
