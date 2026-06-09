package Coding2026;

import java.util.*;

public class Pgm1 {
	Map<Character, Integer> map = new HashMap<>();
	
	public void findDuplicates(String sentence) {
		char[] characters = sentence.toCharArray();
		for(char chars : characters) {
			if(chars == ' ') {
				continue;
			}
			if(map.containsKey(chars)) {
				map.put(chars, map.get(chars)+1);
			}
			else {
				map.put(chars, 1);
			}
		}
		printDuplicates();
		
	}
	
	public void printDuplicates() {
		for(Map.Entry<Character, Integer> m : map.entrySet()) {
			if(m.getValue() >1) {
			System.out.print(m.getKey()+"-"+m.getValue());
			System.out.println();
			}
		}
	}
	
	public static void main(String args[]) {
		new Pgm1().findDuplicates("Manoj Pandey");
	}

}
