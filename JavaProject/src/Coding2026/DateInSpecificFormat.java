package Coding2026;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateInSpecificFormat {

	public static void main(String[] args) {
		String pattern = "MM-dd-yyyy";
		
		SimpleDateFormat format = new SimpleDateFormat(pattern);
		String date = format.format(new Date());
		
		System.out.print(date);
	}

}
