
public class Pgm7 {
//Rotate a array without using temporary array, Input can be integer or character
	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5,6};
		
		for(int i=0;i<arr.length/2;i++) {
			arr[arr.length-i-1] = arr[arr.length-i-1] - arr[i];
			arr[i] = arr[i] + arr[arr.length-i-1];
			arr[arr.length-i-1] = arr[i] - arr[arr.length-i-1];
		}
		for(int j=0;j<arr.length;j++) {
			System.out.println(arr[j]);
		}

	}
}

//int a= 4, b=5;
//b = b-a = 1
//a = a+b = 4+1 =5
//b = a-b = 4
// int a =1 , b=6
//b = b-a = 5
//a = a+b = 1+5 =6
//b = a-b = 6-5=1