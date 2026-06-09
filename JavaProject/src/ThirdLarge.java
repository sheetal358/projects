
public class ThirdLarge {

	public static void main(String[] args) {
		int arr[] = {2, 4, 1, 5, 3, 6};
		int temp;
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
			if(arr[i]<arr[j]) {
			temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			}
			}
		}
		System.out.println(arr[2]);
		
		for(int j=0;j<arr.length;j++) {
			System.out.print(arr[j]+", ");
		}
	}

}
