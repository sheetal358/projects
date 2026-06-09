package Coding2026;

public class MergeSort {

	public static void main(String[] args) {
		int arr[] = {23,65,11,67,43,87};
		int left = 0;
		int right = arr.length-1;
		
		divide(arr, left, right);
		
		//print sorted arr
		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i]+" , ");
		}
		
		
	}

	private static void divide(int[] arr, int left, int right) {
		
		
		if(left < right) {
			int middle = (left+right)/2;
			
			//divide
			divide(arr,left,middle);
			divide(arr, middle+1, right);
			
			//merge
			merge(arr,left,middle,right);
		}
		
	}

	private static void merge(int[] arr, int left, int mid, int right) {
		int n1 = mid-left+1;
		int n2 = right - mid;
		int leftArr[] = new int[n1];
		int rightArr[] = new int[n2];
		
		//copy data
		for(int i=0; i<n1 ; i++) {
		leftArr[i] = arr[left+i];
		}
		for(int i=0; i<n2 ; i++) {
			rightArr[i] = arr[mid+i+1];
		}
		
		int i=0,j =0;
		int k = left;
		
		//merge arrays
		while(i<n1 && j<n2) {
			if(leftArr[i] < rightArr[j]) {
				arr[k] = leftArr[i];
				i++;
			}
			else {
				arr[k] = rightArr[j];
				j++;
			}
			k++;
		}
		
		 // Remaining elements
        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
	}

}
