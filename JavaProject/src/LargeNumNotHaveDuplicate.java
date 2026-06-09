import java.util.*;

public class LargeNumNotHaveDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr = {4, 3, 8, 3, 4, 2,7,5,3,1,2};
		Map<Integer,Integer> map = new HashMap<>();
		
		for(int i=0 ; i<arr.length ;i++) {
			if(map.containsKey(arr[i])) {
				map.put(arr[i], map.get(arr[i])+1);
			}else {
				map.put(arr[i], 1);
			}
			
		}
		
		List<Integer> li = new ArrayList<>();
		
		for(Map.Entry<Integer, Integer> m : map.entrySet()) {
			System.out.println(m.getKey()+":"+m.getValue());
			if(m.getValue() == 1) {
				li.add(m.getKey());
			}
		}
		 if (!li.isEmpty()) {
	            // Sort the list to find the largest unique number
	            Collections.sort(li);
	            System.out.println("Unique numbers: " + li);
	            System.out.println("Largest unique number: " + li.get(li.size() - 1));
	        } else {
	            System.out.println("No unique number found in the array.");
	        }
	}

}
