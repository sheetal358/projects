package Coding2026;

public class PalindromeString {

	public static void main(String[] args) {
		String str = "madame";
		boolean isPal = false;
		char chars[] = str.toCharArray();
		
		for(int i = 0 ; i < chars.length/2-1 ;i++ ) {
			if(chars[i] == chars[chars.length-i-1]) {
				isPal = true;
			}
			else {
				isPal = false;

			}
				
		}
		
		if(isPal) {
			System.out.print(" pal");

		}
		else {
			System.out.print("not pal");

		}
	}

}
