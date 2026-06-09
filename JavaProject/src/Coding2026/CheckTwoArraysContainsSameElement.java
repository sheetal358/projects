package Coding2026;

import java.util.HashMap;
import java.util.Map;

public class CheckTwoArraysContainsSameElement {

	public static void main(String[] args) {
		int arr1[] = {1,2,3,4};
		int arr2[] = {1,2,3,4};
		
		System.out.println(areEqual(arr1, arr2));
		
	}
		
	public static boolean areEqual(int arr1[], int arr2[]) {
		if(arr1.length != arr2.length) {
			return false;
			
		}
		
		Map<Integer, Integer> map = new HashMap<>();
		
		//count elements of array1
		for(int num: arr1) {
			map.put(num, map.getOrDefault(num, 0) + 1);
		}
		
		//reduce count using array2
		for(int num: arr2) {
			if(!map.containsKey(num)) {
				System.out.print("element not present same and extra ele is "+num);
				return false;
			}
			map.put(num, map.get(num)-1);
			
			if(map.get(num) == 0) {
				map.remove(num);
			}
		}
		return map.isEmpty();
	}

}
