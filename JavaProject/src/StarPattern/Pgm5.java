package StarPattern;

public class Pgm5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1; i<=5; i++) {
			//space
			for(int j= 1; j <= 5-i; j++) {
				System.out.print(" ");
			}
			
			//star
			for(int k=1; k<=5; k++) {
				System.out.print("*");
			}
			
			System.out.println();
		}

	}

}

/*
    *****
   *****
  *****
 *****
*****
*/