package Coding2026;

public class RemoveSpaceFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "i am a man";
		
		char ch[]=str.toCharArray();
		StringBuilder sb = new StringBuilder();
		
		for(char c: ch) {
			if(!Character.isWhitespace(c)) {
				sb.append(c);
			}
		}
		
		System.out.print(sb.toString());

	}

}
