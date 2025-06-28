import java.util.*;
import java.util.LinkedList;
public class Dequeue {
    public static void main(String args[]){
        Deque<Integer> dq = new LinkedList<>();
        // dq.addLast(1);
        // dq.addLast(2);
        // dq.addLast(3);
        // dq.addLast(4);
        // dq.addFirst(5);
        // System.out.println(dq);
        // dq.removeLast(); 
        // System.out.println(dq);
        // System.out.println(dq.getFirst());
        // System.out.println(dq.getLast());

        // add is doing add at last
        dq.addLast(10);
        dq.addLast(20);
        dq.addLast(30);
        dq.addLast(40);
        dq.remove();
        dq.add(100);
        System.out.println(dq);
        dq.removeAll(dq);//removes all
        dq.removeFirstOccurrence(1);
    }
}
