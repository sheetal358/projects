
public class Pgm5 {

	public static void main(String[] args) {
				String s = "IceCreAm";
		        char[] chars = s.toCharArray();
		        int left=0;
		        int right= chars.length-1;
		       //System.out.println(right);
		        
		        while(left<right){
		            if(!(chars[left]=='a' || chars[left]=='e' || chars[left]=='i' || chars[left]=='o' || chars[left]=='u' || chars[left]=='A' || chars[left]=='E'
		            		|| chars[left]=='I' || chars[left]=='O' || chars[left]=='U')){
		                left++;
		            }
		            else if(!(chars[right]=='a' || chars[right]=='e' || chars[right]=='i' || chars[right]=='o' 
		            		|| chars[right]=='u' || chars[right]=='A' || chars[right]=='E'
		            		|| chars[right]=='I' || chars[right]=='O' || chars[right]=='U')){
		                right--;
		            }

		            else{
		                char temp = chars[left];
		                chars[left] = chars[right];
		                chars[right] = temp;
		                
		                left++;
		                right--;
		            }
		        }
		        String ss = new String(chars);
		        System.out.println(ss);
		       // Input: s = "IceCreAm"
		        //Output: "AceCreIm"
	}
}
