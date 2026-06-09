
public class Leader2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {16, 17, 4, 3, 5, 2}; //leaders are 17,5,2
		
		int leader = arr[arr.length-1]; //2
		System.out.println(leader);
		
		for(int i=arr.length-2; i>=0; i--) {
			if(leader <= arr[i]) {
				leader = arr[i];
				System.out.println(leader);
			}
			
		}

	}

}
//The earlier provided code has a time complexity of 𝑂(𝑛)
