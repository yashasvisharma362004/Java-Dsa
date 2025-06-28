import java.util.*;
public class StackusingArray {

    class StackA{
        int size = 1000;
        int arr[] = new int[size];
        int top = -1;//start it with -1 jab bhi element add karunga to isko aage badha dunga
        void push(int x){
            top++;
            arr[top] = x;
        }
        int pop(){
            int x = arr[top];
            top--;
            return x;
        }

        int peek(){
            return arr[top];
        }
        int size(){
            return top+1;
        }
    }
    public static void main(String args[]){
        Stack<Integer>s = new Stack<>();
        s.push(6);
        s.push(7);
        s.push(3);
        System.out.println("size of stack before deleting any element"+s.size());
        System.out.println(s.peek());
       System.out.println( s.pop());
       System.out.println(s.size());
        System.out.println(s.push(10));

    }
}
