import java.util.*;
import java.util.LinkedList;
public class implementQueueusingDeque {

    static class Queue{
        Deque<Integer>dq = new LinkedList<>();

        public void add(int x){
            dq.addLast(x);
        }
        public int remove(){
            return dq.removeFirst();
        }
        public int peek(){
            return dq.getFirst();
        }
    }
    public static void main(String args[]){
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.peek());
        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.remove());
    }
}
