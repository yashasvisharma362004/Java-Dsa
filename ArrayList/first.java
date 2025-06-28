//package ArrayList;

import java.util.ArrayList;

public class first {
    public static void main(String args[]){
// similar as vectors
// java collection framework
// ClassName objectName = new ClassName();
        ArrayList<Integer>list = new ArrayList<>(); // () -> my constructor
        ArrayList<String>list2 = new ArrayList<>();
        ArrayList<Boolean>list3 = new ArrayList<>();
        // operation performed on ArrayList
        /*
          1. Add Element -> O(1)
          2. Get Element -> O(1)
          3. Remove Element -> O(n)
          4. Set Element at index -> O(n)
          5. Contains Element -> O(n)  
         */
        // Add Element
         list.add(1);
         list.add(2);
         list.add(3);
        //  System.out.println(list);

         list.add(1,20);
         System.out.println(list);

         // get element
         int element = list.get(2);
         System.out.println(element);

         // Delete
        //  list.remove(2);
        //  System.out.println(list);

         // Set element
         list.set(2, 10);
         System.out.println(list);

         // contains
         System.out.println(list.contains(1));
         System.out.println(list.contains(11));

         // Size
         System.out.println(list.size());

         // print the arrayList
         for(int i=0;i<list.size();i++){
            System.out.println(list.get(i) + " ");
         }

    }
}
