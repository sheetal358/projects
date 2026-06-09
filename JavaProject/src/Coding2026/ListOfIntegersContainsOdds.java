package Coding2026;

import java.util.*;

public class ListOfIntegersContainsOdds {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(4);
		list.add(6);
		boolean isOdd = new ListOfIntegersContainsOdds().containsOdd(list);
		System.out.println(isOdd);
	}

	private boolean containsOdd(List<Integer> list) {
		return list.parallelStream().anyMatch(x -> x%2 != 0);
	}

}
