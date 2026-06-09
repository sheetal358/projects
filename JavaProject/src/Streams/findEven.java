package Streams;

import java.util.Arrays;
import java.util.List;

public class findEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> li = Arrays.asList(10,4,6,34,8,9,90);
		
		li.stream().filter(n-> n%2==0).forEach(System.out::println);

	}

}
