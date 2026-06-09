package Coding2026;

public class BinarySearch {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 5, 63, 65, 89 };

		int result = new BinarySearch().isElementPresent(arr, 65);
		
		if(result == -1) {
			System.out.print("not present in array");
		}
		else {
			System.out.print("present in array");
		}

	}

	private int isElementPresent(int[] arr, int key) {
		int low = 0;
		int high = arr.length - 1;

		while (low <= high) {
			int mid = (low + high) / 2;

			if (arr[mid] < key) {
				low = mid + 1;
			} else if (arr[mid] == key) {
				return mid;
			} else {
				high = mid - 1;
			}

		}
		return -1;
	}
}
