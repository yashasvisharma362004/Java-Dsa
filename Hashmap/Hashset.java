//package Hashmap;
import java.util.*;
public class Hashset {
    public static void main(String args[]){
        HashSet<Integer>set = new HashSet<>();
        //insert
        set.add(1);//same as list
        set.add(2);
        set.add(3);
        set.add(4);
        System.out.println(set);
        //set sirf unique elements leta hai
        if(set.contains(3)){
            System.out.println("set contains 3");
        }else{
            System.out.println("does not contain");
        }

        //remove
        set.remove(4);
        if(set.contains(4)){
            System.out.println("set contains 4");
        }else{
            System.out.println("does not contain 4");
        }
        System.out.println("size of set is" + set.size());

        //iterator
        Iterator it = set.iterator();
        //hasnext fun->return true,false agar vo val present h to return karega true else false
        while(it.hasNext()){
            System.out.println(it.next());
        }
        //jis order mein dalenege to jaruri nhi ki usi order mein milenege valpas
        //unordered data structure
    }
}
