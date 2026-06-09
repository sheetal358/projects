package Coding2026;

import java.util.*;

public class Pgm2 {
	
	public static void main(String[] args) {
		new Pgm2().findDuplicates("I am a java developer and I am aware of it as a human");
	}

	private void findDuplicates(String sentence) {
		Map<String, Integer> map = new HashMap<>();
		String[] words = sentence.split(" ");
		
		for(String word : words) {
			if(map.containsKey(word)) {
				map.put(word, map.get(word)+1);
			}
			else {
				map.put(word, 1);
			}
		}
		
		for(Map.Entry<String, Integer> m : map.entrySet()) {
			if(m.getValue() > 1) {
				System.out.println(m.getKey()+"="+m.getValue());
			}
		}
		
	}

}
