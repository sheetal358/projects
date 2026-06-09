import java.util.HashMap;

public class Pgm6 {

	public static void main(String[] args) {
		String ransomNote = "aa";
		String magazine = "aab";
		
		HashMap<Character, Integer> magaHash = new HashMap<>();

        for (char c : magazine.toCharArray()) {
            magaHash.put(c, magaHash.getOrDefault(c, 0) + 1);
        }

        for (char c : ransomNote.toCharArray()) {
            if (!magaHash.containsKey(c) || magaHash.get(c) <= 0) {
                System.out.println(false);
            }
            magaHash.put(c, magaHash.get(c) - 1);
        }

        System.out.println(true);
	}

}
