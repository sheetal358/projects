public class Pgm2 {

    public static void main(String[] args) {
        String input = "My Name Is Mayank";
        //output - kn ayaM sI emaNyM
        
        // Convert input string to char array
        char[] arr = input.toCharArray();
        int left = 0;
        int right = arr.length - 1; //16

        // Reverse the characters except for spaces
        while (left < right) {
            if (Character.isSpaceChar(arr[left])) {
                left++;  //1
            } else if (Character.isSpaceChar(arr[right])) {
                right--;
            } else {
                // Swap characters
                char temp = arr[left];  //temp = space   
                arr[left] = arr[right]; //arr[1] =
                arr[right] = temp;      //
                left++;
                right--;
            }
        }

        // Convert the char array back to a string
        String reversedString = new String(arr);
        System.out.println(reversedString);  //kn
    }
}
