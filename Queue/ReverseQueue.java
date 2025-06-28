import java.util.Queue;
import java.util.Stack;
import java.util.LinkedList;
public class ReverseQueue {
    public static void main(String[] args) {
        Queue<Integer>q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        System.out.println(q);

        Stack<Integer>st = new Stack<>();
        while(q.size() > 0){
            st.push(q.remove());//q se nikal mein stack mein dal dunga
        }

        while(st.size() > 0){
            q.add(st.pop());//stack se nikal k vapas q mein dal rha hu
        }
        System.out.println(q);
    }
}
