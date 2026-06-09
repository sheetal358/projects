
public class Hello {

	public static void main(String[] args) {
		//to print second largest ele in array
		int arr[] = {1,5,7,9,3,8};
		int max = Integer.MIN_VALUE;
		int secondMax = Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				secondMax = max;
				max = arr[i];
			}
			else if(arr[i]<max && arr[i]>secondMax) {
				secondMax = arr[i]; 
			}
		}
		System.out.println(max);
		System.out.println(secondMax);
	}

}
