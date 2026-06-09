package Coding2026;

import java.util.ArrayList;
import java.util.List;

public class MergeTwoList {

	public static void main(String[] args) {
		List<String> l1 = new ArrayList<>();
		List<String> l2 = new ArrayList<>();
		
		l1.add("1");
		l2.add("2");
		
		List<String> mergedList = new ArrayList<>(l1);
		mergedList.addAll(l2);
		
		System.out.print(mergedList);


	}

}
