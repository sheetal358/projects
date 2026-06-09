import java.util.*;

public class Pgm4 {
	public static void main(String args[]) {
	//	int []nums = {};
		List<Integer> li = Arrays.asList(1,2);
		
		Set<Integer> set = new HashSet<>(li);
		
		List<Integer> li1 = new ArrayList<>(set);

		if(li1.size()==2) {
			System.out.println(li1.get(1));
		}

		else{
			System.out.println(li1.get(0));
		}
		
	}
}
