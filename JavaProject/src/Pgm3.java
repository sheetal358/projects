import java.util.*;

public class Pgm3 {

    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        List<Integer> list3 = new ArrayList<>();
        
        // Sample data
        list1.add(1);
        list1.add(2);
        list1.add(4);
        
        list2.add(1);
        list2.add(3);
        list2.add(4);
        
        int i = 0, j = 0;

        // If both lists are empty, return empty list
        if (list1.size() == 0 && list2.size() == 0) {
            System.out.println("empty " + list3); 
            return;
        }
   
        // Merge logic
        while (i < list1.size() || j < list2.size()) {  //2<3, 2<3
            if (list1.get(i) <= list2.get(j)) {
                list3.add(list1.get(i));
                i++;
            } else if (list1.get(i) >= list2.get(j)) {
                list3.add(list2.get(j));
                j++;
            } else {
                // Both are equal, add once and increment both indices
                list3.add(list1.get(i));
                i++;
                j++;
            }
        }

        
        // Output the merged list
        System.out.println("list3: " + list3); //1,1,2,3
    }
}
