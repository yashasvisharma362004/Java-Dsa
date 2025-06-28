import java.util.*;
public class reverseStack {
    public static void pushAtBottom(Stack<Integer>s,int data){
        // recursion
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }
    public static void reverseStack(Stack<Integer>s){
        if(s.isEmpty()){ 
            return;
        }
        int top = s.pop();
        reverseStack(s);
        pushAtBottom(s, top);
    }

    public static void print(Stack<Integer>s){
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }
    public static void main(String args[]){
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);
        // nikalna kya chaiye tha 5 4 3 2 1
        // ab kya nikla 1 2 3 4 5
        reverseStack(s);
        print(s);
    }
}
