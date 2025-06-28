//package ArrayList;
import java.util.*;

public class sort {
    public static void main(String arg[]){
        // collections.sort(list);
        // in cpp arr.sort();
        ArrayList<Integer>list = new ArrayList<>();
        // jo list sort hoti h vo ascending order mein sort hoti hai
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);
        System.out.println(list);
        Collections.sort(list);// ascending
        System.out.println(list);

        // descending
        Collections.sort(list,Collections.reverseOrder());
        //comparator - funx logic
        System.out.println(list);
    }
}
