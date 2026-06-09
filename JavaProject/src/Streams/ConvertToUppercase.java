package Streams;

import java.util.Arrays;
import java.util.List;

public class ConvertToUppercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> li = Arrays.asList("asd","vb");
		
		li.stream().map(String::toUpperCase).forEach(System.out::println);


	}

}
