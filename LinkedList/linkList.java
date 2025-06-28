//package LinkedList;
import java.util.*;
public class linkList {
    public static void main(String args[]){
        LinkedList<String>l = new LinkedList<>();
        l.add("One");
        l.add("Two");
        l.add("Three");
        l.add("four");
        l.add("Five");
        l.add(2,"F");
        // if we want to create empty linkedList 
        //LinkedList ll = new LinkedList();


        // remove from linkedList
        // l.remove("Two");
        // l.remove(3);
        // l.removeFirst();
        // l.removeLast();
        //System.out.println(l);

        //iterating through linkedList
    //     for(int i=0;i<l.size();i++){
    //         System.out.println(l.get(i));
    //     }
    // System.out.println();

    // convert ll into array using toArray
    //     Object[] a = l.toArray();
    //     for(Object element : a){
    //         System.out.println(element + " ");
    //     }
    //  }

     // size of linkedList 
     System.out.println(l.size());
    

    // remove from first and from last
    // l.removeFirst();
    // l.removeLast();
   // System.out.println(l);

    // add at first or add at last
    l.addFirst("Jo aapki marzi");
    l.addLast("Ten");

    System.out.println(l);

    // ll is slower than ArrayList
    }
     
}
