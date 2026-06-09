package Coding2026;

public class ReverseAString {

	/*public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sentence = "I am here";
		String[] words = sentence.split(" ");
		char[] characters = sentence.toCharArray();
		
		for(int i =words.length-1; i>=0 ;i--) {
			System.out.print(words[i]);
		}
		System.out.println();
		for(int i =characters.length-1; i>=0 ;i--) {
			System.out.print(characters[i]);
		}

	}*/
	public static void main(String[] args) {
		String str = "abc";
		if(str == null) {
			throw new IllegalArgumentException("illegal argument");
		}
		StringBuilder sb = new StringBuilder();
		
		char[] characters = str.toCharArray();
		
		for(int i = characters.length-1; i>=0;i--) {
			sb.append(characters[i]);
		}
		
		System.out.print(sb.toString());
	}

}
