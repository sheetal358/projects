package Coding2026;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 10;
		
		int a = 0;
		int b = 1;

		System.out.print(a+" "+b+" ");

			for(int i=2;i<n;i++) {
				int c = add(a,b);
				System.out.print(c+" ");  //0,1
				a=b;
				b=c;
			}
		}	
	
	public static int add(int a, int b) {
		return a+b;
	}

}
