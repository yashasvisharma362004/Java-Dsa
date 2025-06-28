//package Stack;
import java.util.*;

public class pushatBottom {
    public static void pushAtBottom(Stack<Integer> s,int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();//stack ko khali kar liya
        pushAtBottom(s,data);
        s.push(top);// jo nikala tha vo last mein push karega na
    }

    public static void main(String[] args){
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        pushAtBottom(s,4);
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }
}
// time complexity O(n)
