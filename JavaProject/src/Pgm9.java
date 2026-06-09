import java.util.*;

public class Pgm9 {

	public static void main(String[] args) {
		//Find Repeating elements in array and move them to last without using temporary array
		int arr[]= {1,2,6,3,2,7,8,3,6};  //[1,7,8,2,3,6}
		
		Map<Integer, Integer> map = new HashMap<>();
		
		for(int i=0;i<arr.length;i++) {
			if(map.containsKey(arr[i])) {
				map.put(arr[i], map.get(arr[i])+1);
			}
			else {
				map.put(arr[i], 1);
			}
		}
		
		int index=0;
		
		for(int i=0;i<arr.length;i++) {
			if(map.get(arr[i])==1) {
				arr[index++] = arr[i];
			}
		}
		for(int i=0;i<arr.length;i++) {
			if(map.get(arr[i])>1) {
				arr[index++] = arr[i];
			}
		}
		
		System.out.println(Arrays.toString(arr));
		

	}

}
