package Coding2026;

public class SecondLargestElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,3,5,32,76,79};
		
		int largest = arr[0];          
		int secondLargest = arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(largest < arr[i]) {
				secondLargest = largest;
				largest = arr[i];
			}
			
			else if(arr[i] > secondLargest) {
				secondLargest = arr[i];
			}
		}
		
		System.out.println(secondLargest);

	}

}
