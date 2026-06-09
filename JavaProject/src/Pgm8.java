public class Pgm8 {
    // Find if the array is sorted or not
    public static void main(String[] args) {
        int arr[] = {2, 3, 5};  // Input array

        boolean isSorted = true;  // Assume the array is sorted initially

        for (int i = 0; i < arr.length - 1; i++) {  // Loop till the second-last element
            if (arr[i] > arr[i + 1]) {  // If the current element is greater than the next one
                isSorted = false;  // The array is not sorted
                break;  // No need to check further
            }
        }

        if (isSorted) {
            System.out.println("Array is sorted");
        } else {
            System.out.println("Array is not sorted");
        }
    }
}
