package Streams;

import java.util.Arrays;
import java.util.List;

public class NumberStartingWithOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> li = Arrays.asList(10,4,6,34,8,9,90,15);
		
		li.stream().map(s -> s+"").filter(s -> s.startsWith("1")).forEach(System.out::println);


	}

}
