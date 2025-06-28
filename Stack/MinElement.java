import java.util.*;
public class MinElement {
//in this code we are using extra space if interviewr asks to solve in O(1) thats the unique technique
    Stack<Integer>s = new Stack<>();
    Stack<Integer>ss = new Stack<>();// ek nya stack banauga supporting stack k naam se
    public void push(int x){
       s.push(x);
       if(ss.isEmpty() || ss.peek() >= x ){
            ss.push(x);
            return;
       }
    }
    int pop(){
        if(s.isEmpty()){
            return -1;
        }
        int ans = s.peek();
        s.pop();
        if(ss.peek() == ans){
            ss.pop();
        }
        return ans;
    }
    int getMin(){
        if(ss.isEmpty()){
            return -1;
        }
        else{
            return ss.peek();
        }
    }
    public static void main(String args[]){
        MinElement minstack = new MinElement();
        minstack.push(18);
        minstack.push(19);
        minstack.push(29);
        minstack.push(15);
        minstack.push(16);
    System.out.println("Minimum element is : "+ minstack.getMin());//should print 15
    minstack.pop();//removes 16
    System.out.println("minimum element after pop : " + minstack.getMin());//should print 15
    minstack.pop();//removes 15
    System.out.println("minimum stack after pop : " + minstack.getMin());//should print 18
        
    }
}
