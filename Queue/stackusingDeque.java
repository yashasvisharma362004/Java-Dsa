import java.util.*;
import java.util.LinkedList;
public class stackusingDeque {

    public class Stack{
        Deque<Integer>dq = new LinkedList<>();

        public void push(int x){
            dq.addLast(x);
        }

        public int peek(){
            return dq.getLast();
        }

        public int pop(){
            return dq.removeLast();
        }
    }
    public static}



    