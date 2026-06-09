
public class CheckString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "q2A32";
		char[] ch = str.toCharArray();
		int stringLength = str.length();
		int uppercaseCount = 0;
		
		
		if (stringLength >= 7) {
			System.out.println("in if");
			for (int i = 0; i < str.length(); i++) {
				if (Character.isAlphabetic(ch[i]) || Character.isDigit(ch[i])) {
					if (Character.isUpperCase(ch[i])) {
						uppercaseCount++;
					}
				} else {
					System.out.println("does not contains alphanumeric");
					break;
				}
			}
		} else {
			System.out.println("input should be min of 7chars");
		}

		if (uppercaseCount == 0) {
			System.out.println("does not contain uppercase char");
		}

	}

}
