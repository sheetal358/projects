package Coding2026;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number = 121;
		int original = number;
		int reverse = 0;
		
		// % - remainder
		// / - divident = 10/2 = 5
		
		while(number>0) {
			int digit = number%10; //1  - 12%10 = 2
			reverse = reverse*10 + digit; // 0*10+1 = 1 = 1*10+2 = 12 = 12*10 +1 = 121
			number = number/10; //12
		}
		if(reverse==original) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not palindrome");
		}
		

	}

}
