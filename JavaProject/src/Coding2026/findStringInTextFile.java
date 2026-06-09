package Coding2026;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class findStringInTextFile {

	public static void main(String[] args) throws FileNotFoundException {
		boolean isStringPresent = findStringInFile("sheetal", "loc");
	}

	private static boolean findStringInFile(String string, String location) throws FileNotFoundException {
		File file = new File(location);
		Scanner sc = new Scanner(file);
		
		//read file line by line
		while(sc.hasNextLine()) {
			String line = sc.nextLine();
			if(line.contains(string)) {
				return true;
			}
		}
		sc.close();
		
		return false;
	}

}
