package Streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*public class FindDuplicateInteger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> li = Arrays.asList(10,4,6,34,8,9,90,10,4,15);

		Set<Integer> m = new HashSet<>();
		
		li.stream().filter(n -> !m.add(n)).forEach(System.out::println);

	}

}
*/
//Online Java Compiler
//Use this editor to write, compile and run your Java code online
import java.util.Map;
import java.util.HashMap;

class Main {
 public static void main(String[] args) {
     String Input = "automation";
     char[] s = Input.toCharArray();
     
     Map<Character,Integer> map = new HashMap<>();

     for(int i=s.length -1 ;i >=0; i--){
         if(!map.containsKey(s[i])){
             map.put(s[i],1);
         }
         else{
             map.put(s[i],map.get(s[i])+1);
         }
     }
     
     for(Map.Entry<Character,Integer> m : map.entrySet()){
     System.out.println(m.getKey()+" -> "+m.getValue());
     }
 }
}