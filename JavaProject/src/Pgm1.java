import java.util.*;

public class Pgm1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String word = "sheetal punia";
		
		char[] chars = word.toCharArray();
		
		Map<Character, Integer> map = new HashMap<>();
		
		for(int i=0;i<chars.length;i++) {
			if(!map.containsKey(chars[i])) {
				map.put(chars[i], 1);
			}
			else {
				map.put(chars[i], map.get(chars[i])+1);
			}
		}
		
		for(Map.Entry<Character, Integer> m : map.entrySet()) {
			System.out.println(m.getKey()+" : "+m.getValue());
		}

	}

}
