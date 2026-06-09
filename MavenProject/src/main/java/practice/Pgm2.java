package practice;

public class Pgm2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s ="shEEtal punia";
		s= s.toLowerCase();
		char[] ch = s.toCharArray();
		
		StringBuilder sb = new StringBuilder();
		
		for(int i=0; i<ch.length;i++) {
			if(ch[i]=='a' || ch[i]=='e' || ch[i]=='i' || ch[i]=='o' ||ch[i]=='u') {
				ch[i]= '#';
			}
			sb.append(ch[i]);
		}
		System.out.println(sb.toString());
	}

}

//0,0,0,1,1,1
//3 - HASMAP
//GETVALUE()-1
