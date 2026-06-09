package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortDescendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> li = Arrays.asList(10,4,6,34,8,9,90,10,4,15);
		
		li.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);


	}

}
