import java.util.*;

public class GroupTheAnagrams {

    public static void main(String[] args) {
        String arr[] = {"eat", "tea", "tan", "ate", "nat", "bat"};
        Map<String, List<String>> map = new HashMap<>();
        
        for (int i = 0; i < arr.length; i++) {
            // Convert the string to a char array and sort it
            char[] ch = arr[i].toCharArray();
            Arrays.sort(ch);
            String sortedStr = new String(ch);
            
            // If the map does not contain the sorted string as a key, add it
            if (!map.containsKey(sortedStr)) {
                map.put(sortedStr, new ArrayList<>());
            }
            // Add the original string to the list corresponding to the sorted key
            map.get(sortedStr).add(arr[i]);
        }
        
        // Convert the map values to a list of lists
        List<List<String>> group = new ArrayList<>(map.values());
        System.out.println(group);
    }
}
