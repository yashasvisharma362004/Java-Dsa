import java.util.*;
public class basics {
    public static void main(String args[]){
        Stack<Integer>st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        System.out.println("peek element is"+ st.peek());
        System.out.println("Size of stack is" + st.size());
        System.out.println("Deleting top"+ st.pop());
        System.out.println("Stack is empty or not" + st.isEmpty());
        while(!st.isEmpty()){
            System.out.println(st.pop());
        }

        // st.pop();
        // st.pop();
        // st.pop();
        // st.pop();
        System.out.println(st.isEmpty());

    }
}
