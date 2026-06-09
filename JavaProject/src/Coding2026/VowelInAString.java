package Coding2026;

public class VowelInAString {

	public static void main(String[] args) {
		new VowelInAString().checkVowel("bst");
	}

	private void checkVowel(String string) {
		char[] vowels = { 'a', 'e', 'i', 'o', 'u' };

		char[] chars = string.toCharArray();
		boolean found = false;

		for (int i = 0; i < vowels.length; i++) {
			for (int j = 0; j < chars.length; j++) {
				if (vowels[i] == chars[j]) {
					found = true;
					break;
				}
			}
			if (found) {
				break;
			}
		}

		if (found) {
			System.out.println(" contains vowel");
		} else {
			System.out.println("not contains vowel");

		}
	}

}
