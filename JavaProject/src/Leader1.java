
public class Leader1 {
	public static void main(String[] args) {
		int[] arr = {16, 17, 4, 3, 5, 2}; //leaders are 17,5,2
		boolean flag;
		
		for(int i=0;i<arr.length;i++) {
			flag = false;
			for(int j=i+1;j<arr.length;j++) {
				
				if(arr[i] < arr[j]) {
					flag=true;
					break;
				}
			}
			if(!flag) {
				System.out.println(arr[i]);
			}
		}
	}

}

/*While your approach works correctly, it has a time complexity of 𝑂(𝑛 power 2) , where n is the length of the array. This is because for each element, 
 * you are potentially comparing it with all subsequent elements.
 */