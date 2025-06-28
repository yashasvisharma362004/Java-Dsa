import java.util.*;
import java.util.LinkedList;
public class printallElements {
    public static void main(String args[]){
        Queue<Integer>q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        //rear-> 5 4 3 2 1 ->front
        Queue<Integer>helper = new ArrayDeque<>();
        while(q.size() > 0){//jab tak q mera khali nhi ho jata
            System.out.print(q.peek() + " ");
            helper.add(q.poll());//q se nikal k helper mein daal do

        }
        while(helper.size() > 0){
            //lekin is baar print nhi karvana
            q.add(helper.poll());
        }

    }
}
