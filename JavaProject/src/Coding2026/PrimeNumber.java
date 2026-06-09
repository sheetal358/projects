package Coding2026;

public class PrimeNumber {
	
	//prime number = which comes only in 1 and in own table. divisible by 1 or by own number

	public static void main(String[] args) {
		boolean prime = new PrimeNumber().isPrimeNumber(11);
		System.out.println(prime);

	}

	private boolean isPrimeNumber(int num) {
		if(num == 0 || num==1) {
			return false;
		}
		if(num == 2) {
			return true;
		}
		for(int i=2; i<=num/2;i++) {
			if(num%i == 0) {
				return false;
			}
		}
		return true;

	}

}
