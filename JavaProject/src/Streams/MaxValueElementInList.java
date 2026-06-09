package Streams;

import java.util.Arrays;
import java.util.List;

public class MaxValueElementInList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> li = Arrays.asList(10,4,6,34,8,9,90,10,4,15);
		
		int max = li.stream().max(Integer::compare).get();
		System.out.print(max);

	}

}
