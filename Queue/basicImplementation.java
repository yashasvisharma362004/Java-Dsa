import java.util.*;
import java.util.LinkedList;
public class basicImplementation {
    public static void main(String args[]){
        Queue<Integer>q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);  
        System.out.println(q);
        q.remove();
        //or
        //q.poll();
        System.out.println(q);//front wala remove ho jayega
        System.out.println(q.peek());
        //or
        System.out.println(q.element());
        System.out.println(q.size());
        System.out.println(q.isEmpty());
    }
}
